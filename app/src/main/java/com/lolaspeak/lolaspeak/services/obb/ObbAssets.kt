package com.lolaspeak.lolaspeak.services.obb

import android.content.Context
import android.util.Log
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException
import java.io.InputStream
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile

/**
 * The big content of the app is not in the APK but in one expansion file (OBB):
 *
 *     <external storage>/Android/obb/<package>/main.<versionCode>.<package>.obb      (Context.getObbDir())
 *
 * It is a plain ZIP archive (deflated entries, read with [ZipFile]; built by `./gradlew :app:packageObb`, see
 * tools/obb/README.md) that holds, with the same relative paths they had as APK assets:
 *
 *   models   sherpa/ (offline ASR + TTS), model-en-us/ (Vosk), pronunciada/ (pronunciation scoring), tutor/
 *   images   achievements/, first_launch/, language_test/, media/<table>/<column>/<column>_<id>.<ext> (the images of
 *            the content tables; the DB holds `file:///android_asset/media/...`, see tools/media/build_local_media.py)
 *   videos   video/ (played from the extracted files, see [videoUri])
 *   episodes episode/audio_<id>.m4a, episode/native_<id>.m4a (the episodes play as audio only, see EpisodeMedia;
 *            extracted one at a time by [mediaFile])
 *   data     database/ (the prebuilt Room database and its migration SQL, streamed by BackendDatabase via [open])
 *
 * Images are read from the archive ([open]; Glide: [ObbGlideModelLoader]). Models are native-library inputs
 * that need real files, so they are extracted once to `filesDir/<same relative path>` ([ensureExtracted]).
 * The archive is the only source: a missing OBB is reported by [isAvailable] / [ObbMissingException].
 */
object ObbAssets {

    private const val TAG = "LolaObb"

    /** Top-level folders that live in the OBB (everything else is read from the APK assets). */
    private val OBB_ROOTS = listOf(
        "achievements/", "first_launch/", "language_test/", "video/", "database/", "media/",
        "sherpa/", "model-en-us/", "pronunciada/", "tutor/", "episode/",
    )

    private val extractLocks = ConcurrentHashMap<String, Any>()
    private val extractedThisRun = ConcurrentHashMap.newKeySet<String>()
    private val zipLock = Any()
    @Volatile private var openZip: Pair<String, ZipFile>? = null

    class ObbMissingException(message: String) : IOException(message)

    fun isObbPath(path: String): Boolean = OBB_ROOTS.any { path.startsWith(it) }

    /** The newest `main.<version>.<package>.obb` in the app's OBB folder, or null. */
    fun obbFile(context: Context): File? {
        val dir = context.obbDir ?: return null
        val suffix = ".${context.packageName}.obb"
        return dir.listFiles { file -> file.isFile && file.name.startsWith("main.") && file.name.endsWith(suffix) }
            ?.maxByOrNull { file -> file.name.removePrefix("main.").removeSuffix(suffix).toIntOrNull() ?: -1 }
    }

    fun isAvailable(context: Context): Boolean = obbFile(context) != null

    @Volatile
    private var versionStamp: String? = null

    /**
     * Identifies the OBB file that is installed (size + date): it changes when the content pack is replaced. Glide
     * puts it in the cache key of every picture it loads from the OBB, so pictures that were replaced in a new OBB
     * are not served from the old resource cache (same `file:///android_asset/media/...` address, new picture).
     */
    fun version(context: Context): String = versionStamp ?: synchronized(zipLock) {
        versionStamp ?: (obbFile(context.applicationContext)?.let { "${it.length()}-${it.lastModified()}" } ?: "none")
            .also { versionStamp = it }
    }

    private fun zip(context: Context): ZipFile {
        val file = obbFile(context) ?: throw ObbMissingException(
            "the content pack main.<version>.${context.packageName}.obb is not in ${context.obbDir}"
        )
        val key = "${file.absolutePath}:${file.length()}:${file.lastModified()}"
        openZip?.let { if (it.first == key) return it.second }
        synchronized(zipLock) {
            openZip?.let { if (it.first == key) return it.second }
            openZip?.second?.runCatching { close() }
            return ZipFile(file).also { openZip = key to it }
        }
    }

    /**
     * Opens a bundled file: from the OBB when it is in one of its folders (path relative to the root, e.g.
     * "achievements/streak_power/1_lvl_StreakP_Big.webp"), from the APK assets otherwise.
     */
    fun open(context: Context, path: String): InputStream {
        if (!isObbPath(path)) return context.assets.open(path)
        val archive = zip(context)
        val entry = archive.getEntry(path) ?: throw FileNotFoundException("$path is not in the OBB")
        return archive.getInputStream(entry)
    }

    /** The paths of the files of the OBB under [prefix] (a folder like "tutor/custom/"); empty without an OBB. */
    fun list(context: Context, prefix: String): List<String> {
        val archive = runCatching { zip(context.applicationContext) }.getOrNull() ?: return emptyList()
        val result = ArrayList<String>()
        for (entry in archive.entries()) {
            if (!entry.isDirectory && entry.name.startsWith(prefix)) result += entry.name
        }
        return result
    }

    /** Where [ensureExtracted] puts a file of the OBB. */
    fun extractedFile(context: Context, path: String): File = File(context.filesDir, path)

    /**
     * Copies a text file of the speech models without its carriage returns. Piper's tokens.txt has a line that is a
     * space and an id ("  3"); with CRLF line ends (a Windows checkout of the repo) sherpa-onnx reads it wrongly
     * ("Duplicated token 3") and calls exit(-1), which kills the whole app.
     */
    private fun copyWithoutCr(input: java.io.InputStream, output: java.io.OutputStream) {
        val buffer = ByteArray(1 shl 16)
        while (true) {
            val n = input.read(buffer)
            if (n < 0) break
            var out = 0
            for (i in 0 until n) if (buffer[i] != '\r'.code.toByte()) buffer[out++] = buffer[i]
            output.write(buffer, 0, out)
        }
    }

    /**
     * Extracts every OBB entry whose path starts with [prefix] (a folder like "sherpa/" or a file) to
     * `filesDir/<path>`, once per version of the OBB file; later calls return at once. Blocking: call it from a
     * background thread. Returns `filesDir`, so that `File(result, path)` is the extracted file.
     */
    fun ensureExtracted(context: Context, prefix: String): File {
        val appContext = context.applicationContext
        val root = appContext.filesDir
        if (prefix in extractedThisRun) return root
        val obb = obbFile(appContext) ?: throw ObbMissingException(
            "the content pack main.<version>.${appContext.packageName}.obb is not in ${appContext.obbDir}"
        )
        val stamp = "${obb.name}:${obb.length()}:${obb.lastModified()}"
        val stampFile = File(File(root, ".obb"), prefix.trim('/').replace('/', '_') + ".stamp")
        synchronized(extractLocks.getOrPut(prefix) { Any() }) {
            if (stampFile.exists() && stampFile.readText() == stamp && allExtracted(appContext, prefix)) {
                extractedThisRun += prefix
                return root
            }
            val start = System.currentTimeMillis()
            val archive = zip(appContext)
            var files = 0
            var bytes = 0L
            for (entry in archive.entries()) {
                if (entry.isDirectory || !entry.name.startsWith(prefix)) continue
                val target = File(root, entry.name)
                target.parentFile?.mkdirs()
                val tmp = File(target.path + ".tmp")
                archive.getInputStream(entry).use { input ->
                    tmp.outputStream().use { output ->
                        if (entry.name.startsWith("sherpa/") && entry.name.endsWith(".txt")) copyWithoutCr(input, output)
                        else input.copyTo(output, 1 shl 20)
                    }
                }
                if (target.exists()) target.delete()
                if (!tmp.renameTo(target)) throw IOException("could not extract ${entry.name}")
                files++
                bytes += entry.size
            }
            check(files > 0) { "the OBB has no $prefix" }
            stampFile.parentFile?.mkdirs()
            stampFile.writeText(stamp)
            extractedThisRun += prefix
            Log.d(TAG, "extracted $prefix: $files files, ${bytes / 1_000_000} MB in ${System.currentTimeMillis() - start} ms")
        }
        return root
    }

    /**
     * A video of the OBB (`video/<name>.mp4`) as a `file://` Uri of its extracted copy, for ExoPlayer, VideoView or
     * MediaPlayer. The video folder is extracted at start (Application.prepareObb); a call before that has finished
     * waits for it. Returns an empty Uri when the OBB is missing, so players just show nothing.
     */
    fun videoUri(context: Context, name: String): android.net.Uri {
        val file = videoFile(context, name) ?: return android.net.Uri.EMPTY
        return android.net.Uri.fromFile(file)
    }

    fun videoFile(context: Context, name: String): File? = if (name.isEmpty()) null else runCatching {
        File(ensureExtracted(context, VIDEO_DIR), "$VIDEO_DIR$name.mp4")
    }.onFailure { Log.e(TAG, "video $name is not available", it) }.getOrNull()

    const val VIDEO_DIR = "video/"

    /** The address of a bundled file in the DB / Glide: `file:///android_asset/<path in the OBB>`. */
    const val ASSET_URI_PREFIX = "file:///android_asset/"

    fun isBundledUri(source: String?): Boolean = source != null && source.startsWith(ASSET_URI_PREFIX)

    /**
     * One bundled file of the OBB (a path like "media/pronunciation_phrase_info/audio/audio_5.ogg", or its DB address
     * `file:///android_asset/media/...`) as a real file that MediaPlayer can open. It is extracted when first asked
     * for into `cacheDir/obb-media/<OBB version>/<path>` (a new OBB gets a new folder, the old one is deleted), so
     * the 3,000 recordings are not unpacked at start. Blocking: call it from a background thread. Null when the OBB
     * or the entry is missing.
     */
    fun mediaFile(context: Context, source: String): File? = runCatching {
        val appContext = context.applicationContext
        val path = source.removePrefix(ASSET_URI_PREFIX)
        if (!isObbPath(path)) return@runCatching null
        val archive = zip(appContext)
        val entry = archive.getEntry(path) ?: return@runCatching null
        val root = File(appContext.cacheDir, "obb-media")
        val dir = File(root, version(appContext))
        val target = File(dir, path)
        if (target.exists() && target.length() == entry.size) return@runCatching target
        if (!dir.exists()) root.listFiles()?.forEach { it.deleteRecursively() }   // files of an older OBB
        target.parentFile?.mkdirs()
        val tmp = File(target.path + ".tmp")
        archive.getInputStream(entry).use { input -> tmp.outputStream().use { input.copyTo(it, 1 shl 16) } }
        if (target.exists()) target.delete()
        if (!tmp.renameTo(target)) throw IOException("could not extract $path")
        target
    }.onFailure { Log.e(TAG, "$source is not available", it) }.getOrNull()

    /** The stamp can outlive the files (cleared storage, partial delete): look at the files too. */
    private fun allExtracted(context: Context, prefix: String): Boolean {
        val archive = runCatching { zip(context) }.getOrNull() ?: return false
        for (entry in archive.entries()) {
            if (entry.isDirectory || !entry.name.startsWith(prefix)) continue
            val target = File(context.filesDir, entry.name)
            if (!target.exists() || target.length() != entry.size) return false
        }
        return true
    }
}
