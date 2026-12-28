package com.lolaspeak.lolaspeak.services.recognizer

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.util.Log
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.abs

/**
 * Records the microphone as 16 kHz mono 16-bit PCM and writes a WAV file when stopped.
 *
 * The offline build scores the recording with on-device models that expect 16 kHz audio. `MediaRecorder` + AAC loses
 * the first 100-250 ms of speech to the encoder start-up (the learner's first word was cut or smeared) and is lossy;
 * `AudioRecord` delivers samples within a few ms of [start] and nothing is encoded.
 */
class PcmWavRecorder(private val path: String) {

    private var record: AudioRecord? = null
    private var thread: Thread? = null
    private val pcm = ByteArrayOutputStream()

    @Volatile private var running = false
    @Volatile private var maxAmplitude = 0

    /** @throws IllegalStateException when the microphone cannot be opened (no permission, busy). */
    @SuppressLint("MissingPermission")
    fun start() {
        val minBuffer = AudioRecord.getMinBufferSize(SAMPLE_RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT)
        check(minBuffer > 0) { "AudioRecord is not available (min buffer $minBuffer)" }
        val audioRecord = AudioRecord(
            MediaRecorder.AudioSource.MIC,
            SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            minBuffer * 4,
        )
        check(audioRecord.state == AudioRecord.STATE_INITIALIZED) { "AudioRecord was not initialized" }
        record = audioRecord
        running = true
        audioRecord.startRecording()
        thread = Thread({ readLoop(audioRecord, minBuffer) }, "pcm-recorder").also { it.start() }
    }

    private fun readLoop(audioRecord: AudioRecord, bufferBytes: Int) {
        val buffer = ByteArray(bufferBytes)
        while (running) {
            val read = audioRecord.read(buffer, 0, buffer.size)
            if (read <= 0) {
                if (read < 0) break
                continue
            }
            var peak = 0
            var i = 0
            while (i + 1 < read) {
                val sample = (buffer[i].toInt() and 0xFF) or (buffer[i + 1].toInt() shl 8)
                peak = maxOf(peak, abs(sample.toShort().toInt()))
                i += 2
            }
            if (peak > maxAmplitude) maxAmplitude = peak
            synchronized(pcm) {
                if (pcm.size() < MAX_BYTES) pcm.write(buffer, 0, read)
            }
        }
    }

    /** The loudest sample since the last call (0..32767), like `MediaRecorder.getMaxAmplitude`. */
    fun takeMaxAmplitude(): Int {
        val value = maxAmplitude
        maxAmplitude = 0
        return value
    }

    /** Stops capturing and writes the WAV file. Safe to call twice. */
    fun stop() {
        if (!running && record == null) return
        running = false
        try {
            record?.stop()
        } catch (_: Exception) {
        }
        try {
            thread?.join(500)
        } catch (_: InterruptedException) {
        }
        record?.release()
        record = null
        thread = null
        try {
            writeWav()
        } catch (e: Exception) {
            Log.e(TAG, "could not write $path", e)
        }
    }

    private fun writeWav() {
        val data = synchronized(pcm) { pcm.toByteArray() }
        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put("RIFF".toByteArray())
            putInt(36 + data.size)
            put("WAVE".toByteArray())
            put("fmt ".toByteArray())
            putInt(16)
            putShort(1)                      // PCM
            putShort(1)                      // mono
            putInt(SAMPLE_RATE)
            putInt(SAMPLE_RATE * 2)          // byte rate
            putShort(2)                      // block align
            putShort(16)                     // bits per sample
            put("data".toByteArray())
            putInt(data.size)
        }
        FileOutputStream(File(path)).use {
            it.write(header.array())
            it.write(data)
        }
    }

    companion object {
        private const val TAG = "PcmWavRecorder"
        const val SAMPLE_RATE = 16_000
        private const val MAX_BYTES = SAMPLE_RATE * 2 * 120  // two minutes
    }
}
