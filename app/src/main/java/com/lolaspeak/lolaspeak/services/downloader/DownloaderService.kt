package com.lolaspeak.lolaspeak.services.downloader

import android.content.Context
import android.net.Uri
import androidx.media3.common.MimeTypes
import com.google.common.net.HttpHeaders
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okio.buffer
import okio.sink

class DownloaderService(
    private val downloadDir: File,
    private val context: Context? = null,
) : DownloaderServiceInput {

    private val client = OkHttpClient()
    private val downloadedFiles = ConcurrentHashMap<String, String>()

    override suspend fun downloadFile(url: String, fileName: String?): String? =
        withContext(Dispatchers.IO) {
            try {
                downloadedFiles[url]?.let { return@withContext it }

                // A file of the OBB (`file:///android_asset/episode/...`): its extracted copy. Not put in
                // downloadedFiles, so cleanup() does not delete the shared extraction cache.
                if (ObbAssets.isBundledUri(url)) {
                    val appContext = context ?: return@withContext null
                    return@withContext ObbAssets.mediaFile(appContext, url)?.absolutePath
                }

                if (url.startsWith("file://")) {
                    return@withContext Uri.parse(url).path
                }

                if (!url.startsWith("http")) {
                    return@withContext url
                }

                val response = client.newCall(Request.Builder().url(url).build()).execute()
                val body = response.body
                if (!response.isSuccessful || body == null) {
                    return@withContext null
                }

                val extension = getFileExtension(url, response.header(HttpHeaders.CONTENT_TYPE))
                val baseName = fileName ?: "download_${System.currentTimeMillis()}_${url.hashCode()}"
                val file = File(downloadDir, "$baseName.$extension")

                body.use { responseBody ->
                    file.sink().buffer().use { sink ->
                        responseBody.source().use { source -> sink.writeAll(source) }
                    }
                }

                val absolutePath = file.absolutePath
                downloadedFiles[url] = absolutePath
                absolutePath
            } catch (_: Exception) {
                null
            }
        }

    override suspend fun downloadFiles(urls: List<String>, parallel: Boolean): List<String?> =
        withContext(Dispatchers.IO) {
            if (parallel) {
                coroutineScope {
                    urls.map { url -> async { downloadFile(url, null) } }.awaitAll()
                }
            } else {
                urls.map { downloadFile(it, null) }
            }
        }

    override fun cleanup() {
        for (path in downloadedFiles.values) {
            try {
                File(path).delete()
            } catch (_: Exception) {
            }
        }
        downloadedFiles.clear()
    }

    private fun getFileExtension(url: String, contentType: String?): String {
        if (contentType != null) {
            when {
                contentType.contains(MimeTypes.VIDEO_MP4) || contentType.contains("video/") -> return "mp4"
                contentType.contains(MimeTypes.AUDIO_MPEG) -> return "mp3"
                contentType.contains(MimeTypes.AUDIO_MP4) || contentType.contains("audio/") -> return "m4a"
            }
        }
        return when {
            url.contains(".mp4") -> "mp4"
            url.contains(".mp3") -> "mp3"
            url.contains(".m4a") -> "m4a"
            else -> "tmp"
        }
    }
}
