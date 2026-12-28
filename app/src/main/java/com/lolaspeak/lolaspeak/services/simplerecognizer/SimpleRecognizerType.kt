package com.lolaspeak.lolaspeak.services.simplerecognizer

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import kotlin.Unit
import kotlin.jvm.functions.Function1

interface SimpleRecognizerType {

    fun cancel()
    fun release()
    fun setOnRecognitionHypothesisListener(listener: (String) -> Unit)
    fun start()
    fun start(targetWords: List<String>)
    fun stop()
}
