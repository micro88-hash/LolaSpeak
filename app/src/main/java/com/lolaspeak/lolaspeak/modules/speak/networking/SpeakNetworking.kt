package com.lolaspeak.lolaspeak.modules.speak.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse

class SpeakNetworking(
    private val apiService: NetworkApiService
) : SpeakNetworkingInput {

    override suspend fun getSpeakData(): SpeakResponse? {
        return try {
            apiService.getSpeakData()
        } catch (e: Exception) {
            null
        }
    }
}
