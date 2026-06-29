package com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse
import kotlin.coroutines.Continuation
interface FreeSpeakingCategoryNetworkingInput {

    suspend fun getFreeSpeakingTopics(i: Int): Any
    suspend fun getGeneratedAiChatList(): Any
}
