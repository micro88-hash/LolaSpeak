package com.lolaspeak.engine.platform

import java.io.File

/**
 * The few platform services the engine needs (plain files and a clock).
 * LolaSpeak: the multiplatform expect/actual pair of the tutor project merged into one Android/JVM object.
 */
object Platform {
    /** Reads a UTF-8 text file; throws when it is missing. */
    fun readText(path: String): String = File(path).readText(Charsets.UTF_8)

    /** Reads a file, or null when it is missing or unreadable. */
    fun readBytes(path: String): ByteArray? = File(path).takeIf { it.isFile }?.let { runCatching { it.readBytes() }.getOrNull() }

    /** Writes a file atomically enough for a cache (temp file + rename). Returns false on failure. */
    fun writeBytes(path: String, bytes: ByteArray): Boolean = runCatching {
        val target = File(path)
        target.parentFile?.mkdirs()
        val tmp = File("$path.tmp")
        tmp.writeBytes(bytes)
        if (!tmp.renameTo(target)) { target.delete(); check(tmp.renameTo(target)) }
    }.isSuccess

    fun exists(path: String): Boolean = File(path).exists()

    /** Monotonic milliseconds, for measuring durations. */
    fun millis(): Long = System.nanoTime() / 1_000_000
}

fun joinPath(dir: String, name: String): String = if (dir.endsWith("/")) dir + name else "$dir/$name"
