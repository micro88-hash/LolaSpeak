package com.lolaspeak.lolaspeak.services.simplerecognizer

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
interface SimpleRecognizerType {

    fun cancel(): Unit
    fun release(): Unit
    fun setOnRecognitionHypothesisListener(listener: Function1<String, Unit>): Unit
    fun start(): Unit
    fun start(targetWords: List<String>): Unit
    fun stop(): Unit
}
