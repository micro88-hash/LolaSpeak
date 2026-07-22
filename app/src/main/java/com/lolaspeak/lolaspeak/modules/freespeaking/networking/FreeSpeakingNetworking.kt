package com.lolaspeak.lolaspeak.modules.freespeaking.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse

class FreeSpeakingNetworking(
    private val apiService: NetworkApiService
) : FreeSpeakingNetworkingInput {

    override suspend fun getFreeSpeakingByTopics(): FreeSpeakingByTopicsResponse? {
        return try {
            apiService.getFreeSpeakingByTopics()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getFreeSpeakingProgram(): FreeSpeakingProgramResponse? {
        return try {
            apiService.getFreeSpeakingProgram()
        } catch (e: Exception) {
            null
        }
    }
}
