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
import kotlin.coroutines.Continuation
interface ChatPracticeNetworkingInput {

    suspend fun deleteChat(i: Int, str: String): Any
    suspend fun deleteFreeSpeakingChat(i: Int, z: Boolean): Any
    suspend fun freeSpeakingHint(freeSpeakingHintRequest: FreeSpeakingHintRequest, z: Boolean): Any
    suspend fun freeSpeakingTranslate(freeSpeakingTranslateRequest: FreeSpeakingTranslateRequest): Any
    suspend fun getChatDetails(i: Int, str: String): Any
    suspend fun getFreeSpeakingChatDetails(i: Int, z: Boolean): Any
    suspend fun saveChatPhraseProgress(regularChatProgressRequestParams: RegularChatProgressRequestParams): Any
    suspend fun saveFreeSpeakingProgress(freeSpeakingChatProgressRequestParams: FreeSpeakingChatProgressRequestParams): Any
}
