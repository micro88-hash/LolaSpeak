package com.lolaspeak.lolaspeak.modules.speak.networking

import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse
import kotlin.coroutines.Continuation
interface SpeakNetworkingInput {

    suspend fun getSpeakData(): Any
}
