package com.lolaspeak.lolaspeak.services.recognizer

import com.facebook.appevents.iap.InAppPurchaseConstants
interface RecognizerInput {



    interface Callback {
    fun onError(error: String): Unit
    fun onFileRecorded(index: Int, filepath: String): Unit
    fun onFinalResult(index: Int, hypothesis: String): Unit
    fun onRecognitionStart(): Unit
    fun onRecognized(index: Int, hypothesis: String): Unit
    fun onUserIsSpeaking(isSpeaking: Boolean): Unit
    fun onUserSpeechAmplitude(amplitude: Int): Unit
    }
}
