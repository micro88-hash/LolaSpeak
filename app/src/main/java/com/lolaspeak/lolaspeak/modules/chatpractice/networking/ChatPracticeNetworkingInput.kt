package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse

interface ChatPracticeNetworkingInput {

    suspend fun deleteChat(chatId: Int, difficulty: String): OkResponse?

    suspend fun deleteFreeSpeakingChat(topicId: Int, isUser: Boolean): OkResponse?

    suspend fun freeSpeakingHint(request: FreeSpeakingHintRequest, isUser: Boolean): StringResponse?

    suspend fun freeSpeakingTranslate(request: FreeSpeakingTranslateRequest): StringResponse?

    suspend fun getChatDetails(chatId: Int, difficulty: String): ChatDetails?

    suspend fun getFreeSpeakingChatDetails(topicId: Int, isUser: Boolean): FreeSpeakingChatDetails?

    suspend fun saveChatPhraseProgress(params: RegularChatProgressRequestParams): ChatPhraseProgressResponse?

    suspend fun saveFreeSpeakingProgress(params: FreeSpeakingChatProgressRequestParams): FreeSpeakingProgressResponse?
}
