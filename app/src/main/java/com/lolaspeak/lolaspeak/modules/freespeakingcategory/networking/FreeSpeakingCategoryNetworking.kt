package com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse

class FreeSpeakingCategoryNetworking(
    private val apiService: NetworkApiService
) : FreeSpeakingCategoryNetworkingInput {

    override suspend fun getFreeSpeakingTopics(categoryId: Int): FreeSpeakingCategoryTopicsResponse? {
        return try {
            apiService.getFreeSpeakingCategoryTopics(categoryId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getGeneratedAiChatList(): GeneratedAiChatListResponse? {
        return try {
            apiService.getGeneratedAiChatList()
        } catch (e: Exception) {
            null
        }
    }
}
