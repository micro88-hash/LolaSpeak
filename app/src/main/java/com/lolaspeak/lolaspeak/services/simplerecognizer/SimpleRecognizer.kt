package com.lolaspeak.lolaspeak.services.simplerecognizer

import android.content.Context
import android.util.Log
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper
import java.util.ArrayList
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.text.StringsKt
import org.json.JSONException
import org.json.JSONObject
import org.vosk.Recognizer
import org.vosk.android.RecognitionListener
import org.vosk.android.SpeechService
class SimpleRecognizer : SimpleRecognizerType {
    private var xi: ,
    private var recognizer: Recognizer
    private val speechListener: SimpleRecognizer$speechListener$1
    private var speechService: SpeechService
    fun SimpleRecognizer(context: Context): public {
        VoskModelHelper.initModel$default(VoskModelHelper.INSTANCE, context, null, 2, null)
        speechListener = RecognitionListener() {             override // org.vosk.android.RecognitionListener
        void onError(Exception exception) {
        override // org.vosk.android.RecognitionListener
        void onPartialResult(String hypothesis) {
        override // org.vosk.android.RecognitionListener
        void onTimeout() {
        override // org.vosk.android.RecognitionListener
        void onResult(String hypothesis) {
        SimpleRecognizer.processVoskResult(hypothesis)
        override // org.vosk.android.RecognitionListener
        void onFinalResult(String hypothesis) {
        SimpleRecognizer.processVoskResult(hypothesis)
        }
    }
    fun setOnRecognitionHypothesisListener(listener: Function1<String, Unit>): Unit {
        onRecognitionHypothesisListener = listener
    }
    fun start(targetWords: List<String>): Unit {
        performStart(targetWords)
    }
    fun start(): Unit {
        performStart(emptyList())
    }
    fun performStart(targetWords: List<String>): Unit {
        Recognizer recognizer
        try {
        if (!targetWords.isEmpty()) {
        recognizer = Recognizer(VoskModelHelper.INSTANCE.getRecognitionModel(), 16000.0f, getGrammar(targetWords))
        } else {
        recognizer = Recognizer(VoskModelHelper.INSTANCE.getRecognitionModel(), 16000.0f)
        recognizer = recognizer
        val speechService: SpeechService = SpeechService(recognizer, 16000.0f)
        speechService = speechService
        Intrinsics.checkNotNull(speechService)
        speechService.startListening(speechListener)
        } catch (Exception unused) {
    }
    fun processVoskResult(hypothesis: String): Unit {
        Function1<? super String, Unit> function1
        val parseVoskJsonToText: String = parseVoskJsonToText(hypothesis)
        if (parseVoskJsonToText.length() <= 0 || (function1 = onRecognitionHypothesisListener) == null) {
        return
        function1.invoke(parseVoskJsonToText)
    }
    fun stop(): Unit {
        val speechService: SpeechService = speechService
        if (speechService != null) {
        speechService.stop()
    }
    fun cancel(): Unit {
        val speechService: SpeechService = speechService
        if (speechService != null) {
        speechService.cancel()
    }
    fun release(): Unit {
        cancel()
        val speechService: SpeechService = speechService
        if (speechService != null) {
        speechService.shutdown()
        speechService = null
    }
    fun parseVoskJsonToText(jsonString: String): String {
        val obj: String = trim((CharSequence) jsonString).toString()
        if (!startsWith$default(obj, "{", false, 2, (Object) null) || !endsWith$default(obj, "}", false, 2, (Object) null)) {
        Log.d("VoskParse", "Input string does not look like a JSON object, returning empty: '" + obj + "'")
        return ""
        try {
        val jSONObject: JSONObject = JSONObject(obj)
        if (jSONObject.has("text")) {
        val optString: String = jSONObject.optString("text")
        Intrinsics.checkNotNull(optString)
        if (optString.length() > 0) {
        return optString
        if (jSONObject.has("partial")) {
        val optString2: String = jSONObject.optString("partial")
        Intrinsics.checkNotNull(optString2)
        if (optString2.length() > 0) {
        return optString2
        Log.d("VoskParse", "Neither 'text' nor 'partial' key found with non-empty string in JSON, returning empty: " + obj)
        return ""
        } catch (JSONException e) {
        Log.e("VoskParse", "Error parsing JSON string, returning empty: '" + obj + "'", e)
        return ""
    }
    fun getGrammar(words: List<String>): String {
        val arrayList: ArrayList = ArrayList()
        val str: String = "["
        for (String str2 : words) {
        if (str2.length() > 0 && !arrayList.contains(str2)) {
        str = str + "\"" + str2 + "\", "
        arrayList.add(str2)
        return str + "\"[unk]\"]"
    }
}
