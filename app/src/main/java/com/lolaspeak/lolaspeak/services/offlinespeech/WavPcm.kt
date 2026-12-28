package com.lolaspeak.lolaspeak.services.offlinespeech

import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder

/** Minimal RIFF/WAV reader: PCM 16-bit (any channel count, mixed down to mono) -> float samples. */
object WavPcm {

    class Audio(val samples: FloatArray, val sampleRate: Int)

    fun read(file: File): Audio = read(file.readBytes())

    fun read(bytes: ByteArray): Audio {
        val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        require(bytes.size >= 12 && String(bytes, 0, 4) == "RIFF" && String(bytes, 8, 4) == "WAVE") { "not a WAV file" }
        var pos = 12
        var channels = 1
        var sampleRate = 16_000
        var bitsPerSample = 16
        var format = 1
        while (pos + 8 <= bytes.size) {
            val id = String(bytes, pos, 4)
            val size = buf.getInt(pos + 4)
            val body = pos + 8
            when (id) {
                "fmt " -> {
                    format = buf.getShort(body).toInt() and 0xffff
                    channels = buf.getShort(body + 2).toInt().coerceAtLeast(1)
                    sampleRate = buf.getInt(body + 4)
                    bitsPerSample = buf.getShort(body + 14).toInt()
                }
                "data" -> {
                    require(format == 1 || format == 0xFFFE) { "unsupported WAV format $format" }
                    require(bitsPerSample == 16) { "unsupported bits per sample $bitsPerSample" }
                    // streamed WAV files may have size 0 / -1 in the header: read to the end
                    val length = if (size <= 0 || body + size > bytes.size) bytes.size - body else size
                    val frames = length / (2 * channels)
                    val out = FloatArray(frames)
                    var p = body
                    for (i in 0 until frames) {
                        var sum = 0
                        for (c in 0 until channels) {
                            sum += buf.getShort(p).toInt()
                            p += 2
                        }
                        out[i] = sum / (channels * 32768f)
                    }
                    return Audio(out, sampleRate)
                }
            }
            pos = body + size + (size and 1)
        }
        error("WAV file has no data chunk")
    }
}
