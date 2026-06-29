package com.lolaspeak.lolaspeak.modules.freespeaking.networking

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse
import kotlin.coroutines.Continuation
interface FreeSpeakingNetworkingInput {

    suspend fun getFreeSpeakingByTopics(): Any
    suspend fun getFreeSpeakingProgram(): Any
}
