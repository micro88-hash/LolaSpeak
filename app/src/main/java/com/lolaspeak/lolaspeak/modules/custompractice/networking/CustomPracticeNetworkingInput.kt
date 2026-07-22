package com.lolaspeak.lolaspeak.modules.custompractice.networking

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse

interface CustomPracticeNetworkingInput {
    suspend fun getAiSearchHistory(page: Int): AiSearchHistoryResponse?
    suspend fun generateAiContent(topic: String, type: AiTabLayoutItemType): AiContentGenerateResponse?
    suspend fun getLastGeneratedAiContent(): GeneratedAiContentResponse?
    suspend fun getAiContentSearchPrompts(): AiContentSearchPromptsResponse?
}
