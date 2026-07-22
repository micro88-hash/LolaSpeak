package com.lolaspeak.lolaspeak.modules.readingchats.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse

class ReadingChatsNetworking(
    private val apiService: NetworkApiService
) : ReadingChatsNetworkingInput {

    override suspend fun getReadingChats(): ReadingChatsResponse? {
        return try {
            apiService.getReadingChats()
        } catch (e: Exception) {
            null
        }
    }
}
