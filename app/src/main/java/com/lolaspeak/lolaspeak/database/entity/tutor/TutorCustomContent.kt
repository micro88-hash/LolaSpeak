package com.lolaspeak.lolaspeak.database.entity.tutor

import android.content.Context
import android.util.Log
import com.lolaspeak.engine.content.ContentBundle
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import java.io.File

/**
 * Your own AI Speaking (offline tutor) templates, questions and scenarios, added or changed without touching the DB.
 * How to write them: docs/AI_CHAT_CONTENT.md.
 *
 * Every `*.json` file of these places is read when the tutor starts (later files win over earlier ones):
 *  1. the OBB: `tutor/custom/` (source folder `obb/content/tutor/custom/`, shipped with `gradlew :app:packageObb`)
 *  2. the device: `<external files>/tutor_custom/` = `/sdcard/Android/data/<package>/files/tutor_custom/`
 *     (`adb push my.json ...`, then restart the app: for trying content out without a new OBB)
 *
 * An item with the id of a shipped item replaces it; a new id is added; `remove` hides shipped items.
 * A bad file is skipped (logged with the tag "TutorCustom"), it never stops the tutor. [TutorContentBuilder] applies them.
 */
object TutorCustomContent {

    private const val TAG = "TutorCustom"
    const val OBB_FOLDER = "tutor/custom/"
    const val DEVICE_FOLDER = "tutor_custom"

    /** The custom files in reading order: (name, text). */
    fun files(context: Context): List<Pair<String, String>> {
        val result = ArrayList<Pair<String, String>>()
        runCatching {
            for (path in ObbAssets.list(context, OBB_FOLDER).filter { it.endsWith(".json") }.sorted()) {
                result += path to ObbAssets.open(context, path).bufferedReader(Charsets.UTF_8).use { it.readText() }
            }
        }.onFailure { Log.w(TAG, "OBB custom content not read: ${it.message}") }
        runCatching {
            val dir = context.getExternalFilesDir(DEVICE_FOLDER)
            dir?.listFiles { f: File -> f.isFile && f.name.endsWith(".json") }?.sortedBy { it.name }?.forEach {
                result += it.absolutePath to it.readText(Charsets.UTF_8)
            }
        }.onFailure { Log.w(TAG, "device custom content not read: ${it.message}") }
        return result
    }

    /** Parses the files; a file that does not parse is skipped. */
    fun parse(files: List<Pair<String, String>>): List<TutorCustomFile> = files.mapNotNull { (name, text) ->
        runCatching { ContentBundle.json.decodeFromString(TutorCustomFile.serializer(), text) }
            .onSuccess {
                Log.d(TAG, "$name: ${it.templates.size} templates, ${it.topics.sumOf { t -> t.questions.size }} questions, " +
                    "${it.topics.sumOf { t -> t.scenarios.size }} scenarios, ${it.newTopics.size} new topics, ${it.remove.size} removed")
            }
            .onFailure { Log.e(TAG, "$name skipped: ${it.message}") }
            .getOrNull()
    }
}
