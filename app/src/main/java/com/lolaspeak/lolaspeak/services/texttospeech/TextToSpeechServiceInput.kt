package com.lolaspeak.lolaspeak.services.texttospeech

import java.io.File
import kotlin.coroutines.Continuation
interface TextToSpeechServiceInput {

    suspend fun getAudioFile(str: String, str2: String): Any
}
