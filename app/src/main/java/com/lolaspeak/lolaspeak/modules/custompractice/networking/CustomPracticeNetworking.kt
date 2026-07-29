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
            when (type) {
                AiTabLayoutItemType.AI_CHAT -> apiService.generateAiChat(AiContentGenerateRequest(topic = topic))
                AiTabLayoutItemType.ACCENT -> apiService.generateAiPronunciation(AiContentGenerateRequest(phrase = topic))
                AiTabLayoutItemType.GRAMMAR -> apiService.generateAiGrammarExercise(AiContentGenerateRequest(topic = topic))
                AiTabLayoutItemType.WORDS -> apiService.generateAiWords(AiContentGenerateRequest(topic = topic))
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
