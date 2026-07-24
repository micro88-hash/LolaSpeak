package com.lolaspeak.lolaspeak.services.recognizer

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.media.MediaRecorder
import android.os.Handler
import android.os.Looper
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.FFmpegSession
import com.arthenica.ffmpegkit.ReturnCode
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper
import java.io.IOException
import java.util.Locale
import java.util.TreeSet
import kotlin.text.Regex
import org.vosk.android.RecognitionListener
import org.vosk.android.SpeechService

class Recognizer(
    activity: Activity,
    doNotPermitFirst: Boolean,
) : RecognizerInput, RecognitionListener {

    private var callback: RecognizerInput.Callback? = null
    private var filePath = ""
    private val filesDir: String = activity.filesDir.absolutePath
    private var grammarWords: Array<String> = emptyArray()
    private var currentSegmentIndex = 0
    private var speedUpIsNeeded = false
    private var recognitionInProcess = false
    private var recorder: MediaRecorder? = null
    private var speechService: SpeechService? = null
    private var recognizer: org.vosk.Recognizer? = null
    private val recognizedWordIndices = HashSet<Int>()
    private var endOfSpeechHandler = Handler(Looper.getMainLooper())
    private var phraseTimeoutHandler = Handler(Looper.getMainLooper())
    private var speechAmplitudeHandler = Handler(Looper.getMainLooper())
    private var endOfSpeechTimeout = 0L

    init {
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED &&
            !doNotPermitFirst
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                PERMISSIONS_REQUEST_RECORD_AUDIO,
            )
        }
        initModel(activity)
    }

    private fun initModel(activity: Activity) {
        VoskModelHelper.initModel(activity) { exception: IOException ->
            callback?.onError("Recognition models initialization exception: ${exception.message}")
        }
    }

    private fun cleanText(text: String): String {
        var stripped = Regex("\n").replace(text, "")
        stripped = Regex("\\{").replace(stripped, "")
        stripped = Regex("\\}").replace(stripped, "")

        val splitParts = Regex(":").split(stripped, 0)
        val parts = if (splitParts.isNotEmpty()) {
            val listIterator = splitParts.listIterator(splitParts.size)
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().isNotEmpty()) {
                    break
                }
            }
            splitParts.take(listIterator.nextIndex() + 1).toTypedArray()
        } else {
            emptyArray()
        }

        var obj = Regex("\"").replace(parts[1], "")
        obj = obj.trim()

        if (grammarWords.isEmpty()) {
            return obj
        }

        val splitWords = Regex(" ").split(obj, 0)
        val words = if (splitWords.isNotEmpty()) {
            val listIterator = splitWords.listIterator(splitWords.size)
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().isNotEmpty()) {
                    break
                }
            }
            splitWords.take(listIterator.nextIndex() + 1).toTypedArray()
        } else {
            emptyArray()
        }

        for (wordIndex in words.indices) {
            val grammarIndex = findIndex(grammarWords, words[wordIndex])
            if (grammarIndex > -1) {
                when {
                    wordIndex == grammarIndex -> recognizedWordIndices.add(grammarIndex)
                    grammarIndex + 1 < grammarWords.size &&
                        wordIndex + 1 < words.size &&
                        grammarWords[grammarIndex + 1] == words[wordIndex + 1] -> {
                        recognizedWordIndices.add(grammarIndex)
                    }
                    grammarIndex > 0 &&
                        wordIndex > 0 &&
                        grammarWords[grammarIndex - 1] == words[wordIndex - 1] -> {
                        recognizedWordIndices.add(grammarIndex)
                    }
                }
            }
        }

        var result = ""
        for (index in TreeSet(recognizedWordIndices)) {
            result += grammarWords[index] + " "
        }
        return result
    }

    private fun findIndex(arr: Array<String>, str: String): Int {
        for (index in arr.indices) {
            if (arr[index] == str && index !in recognizedWordIndices) {
                return index
            }
        }
        return -1
    }

    private fun speedUpTrack(path: String, index: Int) {
        val outputPath = "$path.fastForward.wav"
        FFmpegKit.executeAsync("-i $path -filter:a atempo=1.33334 -vn -y $outputPath") { session: FFmpegSession ->
            Handler(Looper.getMainLooper()).post {
                if (ReturnCode.isSuccess(session.returnCode)) {
                    callback?.onFileRecorded(index, outputPath)
                } else {
                    callback?.onError("Failed with code ${session.returnCode}")
                }
            }
        }
    }

    private fun startRecording() {
        stopRecording()
        try {
            val mediaRecorder = MediaRecorder().also { recorder = it }
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC)
            mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            mediaRecorder.setOutputFile(filePath)
            mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            mediaRecorder.setAudioChannels(1)
            mediaRecorder.setAudioEncodingBitRate(128_000)
            mediaRecorder.setAudioSamplingRate(24_000)
            mediaRecorder.prepare()
            mediaRecorder.start()
            callback?.onRecognitionStart()
            speechAmplitudeHandler.postDelayed({ getCurrentAmplitude() }, POLL_INTERVAL_MS)
        } catch (e: Exception) {
            callback?.onError("Starting recorder exception: ${e.message}")
        }
    }

    private fun getCurrentAmplitude() {
        val mediaRecorder = recorder
        if (mediaRecorder == null || !recognitionInProcess) {
            return
        }

        var amplitude = 0
        var isSpeaking = false
        try {
            amplitude = mediaRecorder.maxAmplitude
            isSpeaking = amplitude > MINIMAL_AMPLITUDE
        } catch (_: Exception) {
        }

        if (isSpeaking) {
            cancelEndOfSpeechTimer()
            startEndOfSpeechTimer()
        }
        callback?.onUserIsSpeaking(isSpeaking)
        callback?.onUserSpeechAmplitude(amplitude)
        speechAmplitudeHandler.postDelayed({ getCurrentAmplitude() }, POLL_INTERVAL_MS)
    }

    private fun stopRecording() {
        stopAmplitudeTimer()
        recorder?.let { mediaRecorder ->
            try {
                mediaRecorder.stop()
                mediaRecorder.release()
            } catch (_: Exception) {
            }
            recorder = null
        }
    }

    private fun stopAmplitudeTimer() {
        speechAmplitudeHandler.removeCallbacksAndMessages(null)
    }

    private fun getGrammar(phrase: String): String {
        val uniqueWords = ArrayList<String>()
        var cleaned = phrase.lowercase(Locale.getDefault())
        cleaned = Regex("\\.").replace(cleaned, "")
        cleaned = Regex("\\?").replace(cleaned, "")
        cleaned = Regex("!").replace(cleaned, "")
        cleaned = Regex(",").replace(cleaned, "")
        cleaned = Regex("\\)").replace(cleaned, "")
        cleaned = Regex("\\(").replace(cleaned, "")
        cleaned = Regex(",").replace(cleaned, "")
        cleaned = Regex("\u2019").replace(cleaned, "'") // "’"
        cleaned = Regex("\u201c").replace(cleaned, "")  // "“"
        cleaned = Regex("\\\"").replace(cleaned, "")

        val splitParts = Regex(" ").split(cleaned, 0)
        val words = if (splitParts.isNotEmpty()) {
            val listIterator = splitParts.listIterator(splitParts.size)
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().isNotEmpty()) {
                    break
                }
            }
            splitParts.take(listIterator.nextIndex() + 1).toTypedArray()
        } else {
            emptyArray()
        }

        grammarWords = words
        recognizedWordIndices.clear()

        var grammar = "["
        for (word in words) {
            if (word.isNotEmpty() && word !in uniqueWords) {
                grammar += "\"$word\", "
                uniqueWords.add(word)
            }
        }
        return "$grammar\"[unk]\"]"
    }

    override fun start(
        phraseId: Int,
        phrase: String,
        phraseTimeout: Long,
        endOfSpeechTimeout: Long,
        withRecognition: Boolean,
    ) {
        this.endOfSpeechTimeout = endOfSpeechTimeout
        performStart("recognized_phrase_$phraseId", phraseId, rateIsSlower = false, phrase, withRecognition)
        startPhraseTimer(phraseTimeout)
    }

    override fun start(fileName: String, index: Int, rateIsSlower: Boolean, phrase: String) {
        endOfSpeechTimeout = 0L
        performStart(fileName, index, rateIsSlower, phrase, withRecognition = true)
    }

    private fun performStart(
        fileName: String,
        index: Int,
        rateIsSlower: Boolean,
        phrase: String,
        withRecognition: Boolean,
    ) {
        if (recognitionInProcess) {
            return
        }
        if (withRecognition && VoskModelHelper.recognitionModel == null) {
            callback?.onError("Recognition init exception: recognitionModel is null")
            return
        }

        recognitionInProcess = true
        filePath = "$filesDir/$fileName.wav"
        currentSegmentIndex = index
        speedUpIsNeeded = rateIsSlower
        startRecording()

        if (!withRecognition) {
            return
        }

        try {
            val voskRecognizer = org.vosk.Recognizer(
                VoskModelHelper.recognitionModel,
                16_000.0f,
                getGrammar(phrase),
            )
            recognizer = voskRecognizer
            speechService = SpeechService(voskRecognizer, 16_000.0f).also { it.startListening(this) }
        } catch (e: Exception) {
            stopRecording()
            callback?.onError("Recognition init exception: ${e.message}")
        }
    }

    override fun stop() {
        cancelPhraseTimer()
        cancelEndOfSpeechTimer()
        if (!recognitionInProcess) {
            return
        }
        recognitionInProcess = false
        speechService?.stop()
        stopRecording()
        if (speedUpIsNeeded) {
            speedUpTrack(filePath, currentSegmentIndex)
        } else {
            callback?.onFileRecorded(currentSegmentIndex, filePath)
        }
    }

    override fun cancel() {
        cancelPhraseTimer()
        cancelEndOfSpeechTimer()
        recognitionInProcess = false
        speechService?.cancel()
        stopRecording()
    }

    override fun destroy() {
        cancelPhraseTimer()
        cancelEndOfSpeechTimer()
        recognitionInProcess = false
        speechService?.let { service ->
            service.cancel()
            service.shutdown()
        }
        speechService = null
        stopRecording()
    }

    override fun setListener(callback: RecognizerInput.Callback) {
        this.callback = callback
    }

    override fun onPartialResult(hypothesis: String) {
        callback?.onRecognized(currentSegmentIndex, cleanText(hypothesis))
    }

    override fun onResult(hypothesis: String) {
        callback?.onRecognized(currentSegmentIndex, cleanText(hypothesis))
    }

    override fun onFinalResult(hypothesis: String) {
        val cleaned = cleanText(hypothesis)
        callback?.onRecognized(currentSegmentIndex, cleaned)
        callback?.onFinalResult(currentSegmentIndex, cleaned)
    }

    override fun onError(exception: Exception) {
        callback?.onError("Recognition process exception: ${exception.message}")
    }

    override fun onTimeout() {
    }

    private fun startPhraseTimer(phraseTimeout: Long) {
        if (phraseTimeout > 0) {
            phraseTimeoutHandler.postDelayed({ stop() }, phraseTimeout)
        }
    }

    private fun cancelPhraseTimer() {
        phraseTimeoutHandler.removeCallbacksAndMessages(null)
    }

    private fun startEndOfSpeechTimer() {
        if (endOfSpeechTimeout > 0) {
            endOfSpeechHandler.postDelayed({ stop() }, endOfSpeechTimeout)
        }
    }

    private fun cancelEndOfSpeechTimer() {
        endOfSpeechHandler.removeCallbacksAndMessages(null)
    }

    private companion object {
        private const val MINIMAL_AMPLITUDE = 2000
        private const val POLL_INTERVAL_MS = 100L
        const val PERMISSIONS_REQUEST_RECORD_AUDIO = 1
    }
}
