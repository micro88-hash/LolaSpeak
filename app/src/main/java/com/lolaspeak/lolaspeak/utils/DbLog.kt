package com.lolaspeak.lolaspeak.utils

import android.util.Log
import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.BuildConfig

/**
 * Debug logging for the local DB engine (requests + full responses), debug builds only.
 *
 * Every module has its own tag, so it can be filtered in Logcat, e.g.:
 *   adb logcat -s LolaWords
 *
 * Output per call:
 *   ▶ name(params)
 *   ◀ name OK 12 ms: { pretty JSON of the response, split into several lines if long }
 *   ✖ name FAILED 3 ms: exception + stack trace
 */
object DbLog {
    const val TAG_WORDS = "LolaWords"
    const val TAG_EPISODE = "LolaEpisode"
    const val TAG_PRONUNCIATION = "LolaPronunciation"
    const val TAG_APP_STATE = "LolaAppState"

    /** Logcat truncates a single line at ~4 KB, so long messages are split. */
    private const val CHUNK = 3500

    private val gson by lazy { GsonBuilder().setPrettyPrinting().serializeNulls().create() }

    val enabled: Boolean get() = BuildConfig.DEBUG

    /** Runs [block], logging its parameters, result (as JSON), duration and any error. */
    suspend fun <T> call(tag: String, name: String, vararg params: Pair<String, Any?>, block: suspend () -> T): T {
        if (!enabled) return block()
        val args = params.joinToString(", ") { (key, value) -> "$key=${toJson(value, pretty = false)}" }
        Log.d(tag, "▶ $name($args)")
        val start = System.currentTimeMillis()
        return try {
            val result = block()
            val ms = System.currentTimeMillis() - start
            val body = if (result is Unit) "(no result)" else toJson(result, pretty = true)
            print(tag, Log.DEBUG, "◀ $name OK $ms ms: $body")
            result
        } catch (e: Throwable) {
            val ms = System.currentTimeMillis() - start
            Log.e(tag, "✖ $name FAILED $ms ms: ${e.javaClass.simpleName}: ${e.message}", e)
            throw e
        }
    }

    /** Detail line from inside an engine (which words were picked, progress changes, ...). */
    fun d(tag: String, message: String) {
        if (enabled) print(tag, Log.DEBUG, message)
    }

    private fun toJson(value: Any?, pretty: Boolean): String = when (value) {
        null -> "null"
        is String, is Number, is Boolean -> value.toString()
        else -> runCatching { if (pretty) gson.toJson(value) else gson.toJson(value).replace(Regex("\\s+"), " ") }
            .getOrElse { value.toString() }
    }

    private fun print(tag: String, priority: Int, message: String) {
        if (message.length <= CHUNK) {
            Log.println(priority, tag, message)
            return
        }
        // split on line breaks where possible so JSON stays readable
        var rest = message
        var part = 1
        while (rest.isNotEmpty()) {
            var end = minOf(CHUNK, rest.length)
            if (end < rest.length) rest.lastIndexOf('\n', end).takeIf { it > 0 }?.let { end = it }
            Log.println(priority, tag, (if (part > 1) "…(cont. $part) " else "") + rest.substring(0, end))
            rest = rest.substring(end).trimStart('\n')
            part++
        }
    }
}
