package com.lolaspeak.lolaspeak.services.audiorecorder

import android.content.Context
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Handler
import android.os.Looper
import com.lolaspeak.lolaspeak.extensions.maxAmplitude
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AudioRecorderService(
    context: Context,
) : AudioRecorderServiceType {

    private val filesDir: File = context.filesDir
    private val floatWindow = FloatArray(FULL_BUFFER_SIZE)
    private val recordingBuffer = mutableListOf<Short>()
    private val isRecording = AtomicBoolean(false)
    private val mainHandler = Handler(Looper.getMainLooper())
    private val startOfSpeechHandler = Handler(Looper.getMainLooper())
    private val endOfSpeechHandler = Handler(Looper.getMainLooper())
    private val wholeSpeechHandler = Handler(Looper.getMainLooper())

    private var callback: AudioRecorderServiceType.Callback? = null
    private var audioRecord: AudioRecord? = null
    private var recordingThread: Thread? = null
    private var startOfSpeechTimeout = 0L
    private var endOfSpeechTimeout = 0L
    private var hasStartedWholeTimeout = false
    private var recordingThreadStartTime = 0L
    @Volatile private var peakAmplitude = 0

    override fun setListener(callback: AudioRecorderServiceType.Callback) {
        this.callback = callback
    }

    override fun initialize() {
        if (audioRecord != null) {
            return
        }
        val record = AudioRecord(
            MediaRecorder.AudioSource.MIC,
            SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            AUDIO_RECORD_BUFFER_SIZE,
        )
        audioRecord = record
        record.startRecording()
    }

    override fun start(startOfSpeechTimeout: Long, endOfSpeechTimeout: Long, wholeSpeechTimeout: Long) {
        if (isRecording.get() || audioRecord == null) {
            return
        }
        this.startOfSpeechTimeout = startOfSpeechTimeout
        this.endOfSpeechTimeout = endOfSpeechTimeout
        hasStartedWholeTimeout = false
        peakAmplitude = 0
        startOfSpeechHandler.removeCallbacksAndMessages(null)
        endOfSpeechHandler.removeCallbacksAndMessages(null)
        wholeSpeechHandler.removeCallbacksAndMessages(null)
        clearBuffers()
        isRecording.set(true)
        startOfSpeechHandler.postDelayed({ stop() }, startOfSpeechTimeout)
        recordingThreadStartTime = System.currentTimeMillis()
        val thread = Thread {
            // offline a pause between words must not end the recording: at least 1.8 s of quiet
            val effectiveEnd = if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) maxOf(endOfSpeechTimeout, 1800L) else endOfSpeechTimeout
            runRecordingLoop(effectiveEnd, wholeSpeechTimeout)
        }
        thread.start()
        recordingThread = thread
    }

    private fun runRecordingLoop(endOfSpeechTimeout: Long, wholeSpeechTimeout: Long) {
        val buffer = ShortArray(INPUT_BUFFER_SIZE)
        while (isRecording.get()) {
            val record = audioRecord ?: break
            val read = record.read(buffer, 0, INPUT_BUFFER_SIZE)
            if (read <= 0) {
                continue
            }

            val samples = FloatArray(read) { index -> buffer[index] / 32768.0f }
            synchronized(floatWindow) {
                System.arraycopy(floatWindow, INPUT_BUFFER_SIZE, floatWindow, 0, FLOAT_WINDOW_SHIFT)
                System.arraycopy(samples, 0, floatWindow, FLOAT_WINDOW_SHIFT, INPUT_BUFFER_SIZE)
            }
            synchronized(recordingBuffer) {
                for (index in 0 until read) {
                    recordingBuffer.add(buffer[index])
                }
            }

            var isSpeaking = false
            val amplitude = buffer.maxAmplitude
            if (amplitude > peakAmplitude) peakAmplitude = amplitude
            // relative to the loudest sound heard, so the quiet words of a quiet microphone still count as speech
            val speechLevel = maxOf(MIN_SPEECH_AMPLITUDE, minOf(MINIMAL_AMPLITUDE, (peakAmplitude * RELATIVE_SPEECH_LEVEL).toInt()))
            if (System.currentTimeMillis() - recordingThreadStartTime >= INITIAL_CALLBACK_DELAY &&
                amplitude > speechLevel
            ) {
                isSpeaking = true
                startOfSpeechHandler.removeCallbacksAndMessages(null)
                endOfSpeechHandler.removeCallbacksAndMessages(null)
                endOfSpeechHandler.postDelayed({ stop() }, endOfSpeechTimeout)
                if (!hasStartedWholeTimeout) {
                    hasStartedWholeTimeout = true
                    wholeSpeechHandler.postDelayed({ stop() }, wholeSpeechTimeout)
                }
            }

            val speaking = isSpeaking
            mainHandler.post {
                callback?.onUserIsSpeaking(speaking)
                callback?.onUserSpeechAmplitude(amplitude)
                callback?.onSlidingWindowResult(copyFloatWindow().toTypedArray())
            }
        }
    }

    private fun copyFloatWindow(): FloatArray {
        synchronized(floatWindow) {
            return floatWindow.copyOf()
        }
    }

    private fun stopInternal(notifyListener: Boolean) {
        val wasRecording = isRecording.getAndSet(false)
        try {
            recordingThread?.join()
        } catch (_: InterruptedException) {
            Thread.currentThread().interrupt()
        }
        recordingThread = null
        startOfSpeechHandler.removeCallbacksAndMessages(null)
        endOfSpeechHandler.removeCallbacksAndMessages(null)
        wholeSpeechHandler.removeCallbacksAndMessages(null)
        if (notifyListener && wasRecording) {
            mainHandler.post { callback?.onRecordingFinished() }
        }
    }

    override fun stop() {
        stopInternal(notifyListener = true)
    }

    override fun cancel() {
        stopInternal(notifyListener = false)
    }

    override fun release() {
        cancel()
        clearBuffers()
        audioRecord?.let { record ->
            try {
                record.stop()
            } catch (_: IllegalStateException) {
            }
            record.release()
        }
        audioRecord = null
    }

    private fun clearBuffers() {
        synchronized(floatWindow) {
            floatWindow.fill(0.0f)
        }
        synchronized(recordingBuffer) {
            recordingBuffer.clear()
        }
    }

    suspend fun saveToWavFile(): String = withContext(Dispatchers.IO) {
        val wavData = getWavData()
        val file = File(filesDir, "current_recording.wav")
        file.deleteOnExit()
        try {
            FileOutputStream(file).use { it.write(wavData) }
            file.absolutePath
        } catch (e: IOException) {
            throw IOException("Failed to save recording to file: ${file.absolutePath}", e)
        }
    }

    override fun getWavData(): ByteArray {
        val pcmData: ByteArray
        synchronized(recordingBuffer) {
            if (recordingBuffer.isEmpty()) {
                throw IOException("Recording buffer is empty, cannot save WAV file.")
            }
            val shorts = recordingBuffer.toShortArray()
            val order = ByteBuffer.allocate(shorts.size * 2).order(ByteOrder.LITTLE_ENDIAN)
            for (sample in shorts) {
                order.putShort(sample)
            }
            pcmData = order.array()
        }
        return createWavHeader(pcmData.size, SAMPLE_RATE) + pcmData
    }

    private fun createWavHeader(pcmDataSize: Int, sampleRate: Int): ByteArray {
        val order = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        order.put("RIFF".toByteArray(Charsets.UTF_8))
        order.putInt(pcmDataSize + 36)
        order.put("WAVE".toByteArray(Charsets.UTF_8))
        order.put("fmt ".toByteArray(Charsets.UTF_8))
        order.putInt(16)
        order.putShort(1)
        order.putShort(1)
        order.putInt(sampleRate)
        order.putInt(sampleRate * 2)
        order.putShort(2)
        order.putShort(16)
        order.put("data".toByteArray(Charsets.UTF_8))
        order.putInt(pcmDataSize)
        return order.array()
    }

    private companion object {
        private const val FULL_BUFFER_SIZE = 16000
        private const val INPUT_BUFFER_SIZE = 1600
        private const val FLOAT_WINDOW_SHIFT = FULL_BUFFER_SIZE - INPUT_BUFFER_SIZE
        private const val SAMPLE_RATE = 16000
        private const val AUDIO_RECORD_BUFFER_SIZE = 3200
        private const val MINIMAL_AMPLITUDE = 1500
        private const val MIN_SPEECH_AMPLITUDE = 250
        private const val RELATIVE_SPEECH_LEVEL = 0.12f
        private const val INITIAL_CALLBACK_DELAY = 200L
    }
}
