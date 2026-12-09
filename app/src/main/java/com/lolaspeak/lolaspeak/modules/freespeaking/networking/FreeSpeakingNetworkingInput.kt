package com.lolaspeak.lolaspeak.modules.freespeaking.networking

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse

interface FreeSpeakingNetworkingInput {
    suspend fun getFreeSpeakingByTopics(): FreeSpeakingByTopicsResponse?
    suspend fun getFreeSpeakingProgram(): FreeSpeakingProgramResponse?
}
