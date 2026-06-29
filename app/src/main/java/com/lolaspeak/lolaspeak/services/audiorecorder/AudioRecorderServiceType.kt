package com.lolaspeak.lolaspeak.services.audiorecorder

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.io.IOException
import kotlin.coroutines.Continuation
interface AudioRecorderServiceType {



    interface Callback {
    fun onRecordingFinished(): Unit
    fun onSlidingWindowResult(floatWindow: Array<Float>): Unit
    fun onUserIsSpeaking(isSpeaking: Boolean): Unit
    fun onUserSpeechAmplitude(amplitude: Int): Unit
    }
}
