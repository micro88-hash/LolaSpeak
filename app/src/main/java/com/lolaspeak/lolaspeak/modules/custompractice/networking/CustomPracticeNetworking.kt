package com.lolaspeak.lolaspeak.modules.custompractice.networking

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateRequest
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse

class CustomPracticeNetworking(
    private val apiService: NetworkApiService
) : CustomPracticeNetworkingInput {

    override suspend fun getAiSearchHistory(page: Int): AiSearchHistoryResponse? {
        return try {
            apiService.getAiSearchHistory(page)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun generateAiContent(
        topic: String,
        type: AiTabLayoutItemType
    ): AiContentGenerateResponse? {
        return try {
            val request = AiContentGenerateRequest(id = 0, topic = topic, phrase = "")
            when (type) {
                AiTabLayoutItemType.AI_CHAT -> apiService.generateAiChat(request)
                AiTabLayoutItemType.ACCENT -> apiService.generateAiPronunciation(request)
                AiTabLayoutItemType.GRAMMAR -> apiService.generateAiGrammarExercise(request)
                AiTabLayoutItemType.WORDS -> apiService.generateAiWords(request)
            }
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getLastGeneratedAiContent(): GeneratedAiContentResponse? {
        return try {
            apiService.getLastGeneratedAiContent()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getAiContentSearchPrompts(): AiContentSearchPromptsResponse? {
        return try {
            apiService.getAiContentSearchPrompts()
        } catch (e: Exception) {
            null
        }
    }
}
