package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class ChatPracticeNetworking(
    private val apiService: BackendService,
) : ChatPracticeNetworkingInput {

    override suspend fun deleteChat(chatId: Int, difficulty: String): OkResponse? {
        return try {
            apiService.deleteChat(chatId, difficulty)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteFreeSpeakingChat(topicId: Int, isUser: Boolean): OkResponse? {
        return try {
            apiService.deleteFreeSpeakingChat(topicId, if (isUser) 1 else 0)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun freeSpeakingHint(request: FreeSpeakingHintRequest, isUser: Boolean): StringResponse? {
        return try {
            apiService.freeSpeakingHint(request, if (isUser) 1 else 0)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun freeSpeakingTranslate(request: FreeSpeakingTranslateRequest): StringResponse? {
        return try {
            apiService.freeSpeakingTranslate(request)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getChatDetails(chatId: Int, difficulty: String): ChatDetails? {
        return try {
            apiService.getChatDetails(chatId, difficulty)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getFreeSpeakingChatDetails(chatId: Int, isUser: Boolean): FreeSpeakingChatDetails? {
        return try {
            apiService.getFreeSpeakingChatDetails(chatId, if (isUser) 1 else 0)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun saveChatPhraseProgress(
        params: RegularChatProgressRequestParams,
    ): ChatPhraseProgressResponse? {
        return try {
            apiService.saveChatPhraseProgress(params)
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun saveFreeSpeakingProgress(
        params: FreeSpeakingChatProgressRequestParams,
    ): FreeSpeakingProgressResponse? {
        return try {
            apiService.saveFreeSpeakingProgress(params)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
