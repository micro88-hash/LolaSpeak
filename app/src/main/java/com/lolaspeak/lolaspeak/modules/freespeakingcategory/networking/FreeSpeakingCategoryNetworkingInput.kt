package com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse

interface FreeSpeakingCategoryNetworkingInput {

    suspend fun getFreeSpeakingTopics(categoryId: Int): FreeSpeakingCategoryTopicsResponse?

    suspend fun getGeneratedAiChatList(): GeneratedAiChatListResponse?
}
