package com.lolaspeak.lolaspeak.modules.readingchats.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse

class ReadingChatsNetworking(
    private val apiService: BackendService
) : ReadingChatsNetworkingInput {

    override suspend fun getReadingChats(): ReadingChatsResponse? {
        return try {
            apiService.getReadingChats()
        } catch (e: Exception) {
            null
        }
    }
}
