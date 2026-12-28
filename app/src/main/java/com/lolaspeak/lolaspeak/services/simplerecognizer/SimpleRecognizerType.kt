package com.lolaspeak.lolaspeak.services.simplerecognizer

interface SimpleRecognizerType {

    fun cancel()
    fun release()
    fun setOnRecognitionHypothesisListener(listener: (String) -> Unit)
    fun start()
    fun start(targetWords: List<String>)
    fun stop()
}
