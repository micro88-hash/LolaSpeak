package com.lolaspeak.lolaspeak.services.recognizer

import android.app.Activity
import android.media.MediaRecorder
import android.os.Handler
import android.os.Looper
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.FFmpegSession
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback
import com.arthenica.ffmpegkit.ReturnCode
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.revenuecat.purchases.common.Constants
import com.sun.jna.Callback
import io.sentry.SentryEvent
import java.io.IOException
import java.util.ArrayList
import java.util.HashSet
import java.util.Iterator
import java.util.List
import java.util.ListIterator
import java.util.Locale
import java.util.Set
import java.util.TreeSet
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.text.Regex
import org.vosk.android.RecognitionListener
import org.vosk.android.SpeechService
class Recognizer : RecognizerInput, RecognitionListener {
    private var k: ,
    private val PERMISSIONS_REQUEST_RECORD_AUDIO: Int
    private val POLL_INTERVAL_MS: Long
    private var callback: Callback
    private var currentSegmentIndex: Int
    private var endOfSpeechHandler: Handler
    private var endOfSpeechTimeout: Long
    private var filePath: String
    private val filesDir: String
    private var grammarWords: Array<String>
    private var phraseTimeoutHandler: Handler
    private var recognitionInProcess: Boolean
    private val recognizedWordIndices: Set<Integer>
    private var recognizer: Recognizer
    private var recorder: MediaRecorder
    private var speechAmplitudeHandler: Handler
    private var speechService: SpeechService
    private var speedUpIsNeeded: Boolean
    fun onTimeout(): Unit {

    }
    fun Recognizer(activity: Activity, z: Boolean): public {
        filePath = ""
        filesDir = activity.getFilesDir().getAbsolutePath()
        grammarWords = String[0]
        recognizedWordIndices = HashSet()
        endOfSpeechHandler = Handler(Looper.getMainLooper())
        phraseTimeoutHandler = Handler(Looper.getMainLooper())
        speechAmplitudeHandler = Handler(Looper.getMainLooper())
        if (ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0 && !z) {
        ActivityCompat.requestPermissions(activity, String[]{"android.permission.RECORD_AUDIO"}, 1)
        initModel(activity)
    }
    fun initModel(activity: Activity): Unit {
        VoskModelHelper.INSTANCE.initModel(activity, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit initModel$lambda$0
        initModel$lambda$0 = Recognizer.initModel$lambda$0(Recognizer.this, (IOException) obj)
        return initModel$lambda$0
        })
    }
    fun getCurrentAmplitude(): Unit {
        int i
        val mediaRecorder: MediaRecorder = recorder
        if (mediaRecorder == null || !recognitionInProcess) {
        return
        val z: Boolean = false
        try {
        Intrinsics.checkNotNull(mediaRecorder)
        i = mediaRecorder.getMaxAmplitude()
        if (i > 2000) {
        z = true
        } catch (Exception unused) {
        i = 0
        if (z) {
        cancelEndOfSpeechTimer()
        startEndOfSpeechTimer()
        val callback: Callback = callback
        if (callback != null) {
        callback.onUserIsSpeaking(z)
        val callback2: Callback = callback
        if (callback2 != null) {
        callback2.onUserSpeechAmplitude(i)
        speechAmplitudeHandler.postDelayed(Recognizer$$ExternalSyntheticLambda0(this), 100L)
    }
    fun stopRecording(): Unit {
        stopAmplitudeTimer()
        val mediaRecorder: MediaRecorder = recorder
        if (mediaRecorder != null) {
        try {
        Intrinsics.checkNotNull(mediaRecorder)
        mediaRecorder.stop()
        val mediaRecorder2: MediaRecorder = recorder
        Intrinsics.checkNotNull(mediaRecorder2)
        mediaRecorder2.release()
        } catch (Exception unused) {
        recorder = null
    }
    fun stopAmplitudeTimer(): Unit {
        speechAmplitudeHandler.removeCallbacksAndMessages(null)
    }
    fun getGrammar(phrase: String): String {
        List emptyList
        val arrayList: ArrayList = ArrayList()
        val locale: Locale = Locale.getDefault()
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)")
        val lowerCase: String = phrase.toLowerCase(locale)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        val split: List<String> = Regex(" ").split(Regex("\\\"").replace(Regex("“").replace(Regex("’").replace(Regex("\\)").replace(Regex("\\(").replace(Regex("\\)").replace(Regex(",").replace(Regex("!").replace(Regex("\\?").replace(Regex("\\.").replace(lowerCase, ""), ""), ""), ""), ""), ""), ""), "'"), ""), ""), 0)
        if (!split.isEmpty()) {
        val listIterator: ListIterator<String> = split.listIterator(split.size())
        while (listIterator.hasPrevious()) {
        if (listIterator.previous().length() != 0) {
        emptyList = take(split, listIterator.nextIndex() + 1)
        break
        emptyList = emptyList()
        val strArr: Array<String> = (String[]) emptyList.toArray(String[0])
        grammarWords = strArr
        recognizedWordIndices.clear()
        val str: String = "["
        for (String str2 : strArr) {
        if (str2.length() > 0 && !arrayList.contains(str2)) {
        str = str + "\"" + str2 + "\", "
        arrayList.add(str2)
        return str + "\"[unk]\"]"
    }
    fun start(phraseId: Int, phrase: String, phraseTimeout: Long, endOfSpeechTimeout: Long, withRecognition: Boolean): Unit {
        endOfSpeechTimeout = endOfSpeechTimeout
        performStart("recognized_phrase_" + phraseId, phraseId, false, phrase, withRecognition)
        startPhraseTimer(phraseTimeout)
    }
    fun start(fileName: String, index: Int, rateIsSlower: Boolean, phrase: String): Unit {
        endOfSpeechTimeout = 0L
        performStart(fileName, index, rateIsSlower, phrase, true)
    }
    fun performStart(fileName: String, index: Int, rateIsSlower: Boolean, phrase: String, withRecognition: Boolean): Unit {
        if (recognitionInProcess) {
        return
        if (withRecognition && VoskModelHelper.INSTANCE.getRecognitionModel() == null) {
        val callback: Callback = callback
        if (callback != null) {
        callback.onError("Recognition init exception: recognitionModel is null")
        return
        return
        recognitionInProcess = true
        filePath = filesDir + DomExceptionUtils.SEPARATOR + fileName + ".wav"
        currentSegmentIndex = index
        speedUpIsNeeded = rateIsSlower
        startRecording()
        if (withRecognition) {
        try {
        recognizer = org.vosk.Recognizer(VoskModelHelper.INSTANCE.getRecognitionModel(), 16000.0f, getGrammar(phrase))
        val speechService: SpeechService = SpeechService(recognizer, 16000.0f)
        speechService = speechService
        Intrinsics.checkNotNull(speechService)
        speechService.startListening(this)
        } catch (Exception e) {
        stopRecording()
        val callback2: Callback = callback
        if (callback2 != null) {
        callback2.onError("Recognition init exception: " + e.getMessage())
    }
    fun stop(): Unit {
        cancelPhraseTimer()
        cancelEndOfSpeechTimer()
        if (recognitionInProcess) {
        recognitionInProcess = false
        val speechService: SpeechService = speechService
        if (speechService != null) {
        Intrinsics.checkNotNull(speechService)
        speechService.stop()
        stopRecording()
        if (speedUpIsNeeded) {
        speedUpTrack(filePath, currentSegmentIndex)
        return
        val callback: Callback = callback
        if (callback != null) {
        callback.onFileRecorded(currentSegmentIndex, filePath)
    }
    fun cancel(): Unit {
        cancelPhraseTimer()
        cancelEndOfSpeechTimer()
        recognitionInProcess = false
        val speechService: SpeechService = speechService
        if (speechService != null) {
        Intrinsics.checkNotNull(speechService)
        speechService.cancel()
        stopRecording()
    }
    fun destroy(): Unit {
        cancelPhraseTimer()
        cancelEndOfSpeechTimer()
        recognitionInProcess = false
        val speechService: SpeechService = speechService
        if (speechService != null) {
        Intrinsics.checkNotNull(speechService)
        speechService.cancel()
        val speechService2: SpeechService = speechService
        Intrinsics.checkNotNull(speechService2)
        speechService2.shutdown()
        speechService = null
        stopRecording()
    }
    fun setListener(callback: Callback): Unit {
        callback = callback
    }
    fun onPartialResult(hypothesis: String): Unit {
        val callback: Callback = callback
        if (callback != null) {
        callback.onRecognized(currentSegmentIndex, cleanText(hypothesis))
    }
    fun onResult(hypothesis: String): Unit {
        val callback: Callback = callback
        if (callback != null) {
        callback.onRecognized(currentSegmentIndex, cleanText(hypothesis))
    }
    fun onFinalResult(hypothesis: String): Unit {
        val cleanText: String = cleanText(hypothesis)
        val callback: Callback = callback
        if (callback != null) {
        callback.onRecognized(currentSegmentIndex, cleanText)
        val callback2: Callback = callback
        if (callback2 != null) {
        callback2.onFinalResult(currentSegmentIndex, cleanText)
    }
    fun onError(exception: Exception): Unit {
        val callback: Callback = callback
        if (callback != null) {
        callback.onError("Recognition process exception: " + exception.getMessage())
    }
    fun startPhraseTimer(phraseTimeout: Long): Unit {
        if (phraseTimeout > 0) {
        phraseTimeoutHandler.postDelayed(Recognizer$$ExternalSyntheticLambda2(this), phraseTimeout)
    }
    fun cancelPhraseTimer(): Unit {
        phraseTimeoutHandler.removeCallbacksAndMessages(null)
    }
    fun startEndOfSpeechTimer(): Unit {
        if (endOfSpeechTimeout > 0) {
        endOfSpeechHandler.postDelayed(Recognizer$$ExternalSyntheticLambda2(this), endOfSpeechTimeout)
    }
    fun cancelEndOfSpeechTimer(): Unit {
        endOfSpeechHandler.removeCallbacksAndMessages(null)
    }
}
