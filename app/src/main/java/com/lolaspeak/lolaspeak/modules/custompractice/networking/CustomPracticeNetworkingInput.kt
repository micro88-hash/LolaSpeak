package com.lolaspeak.lolaspeak.modules.custompractice.networking

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse
import kotlin.coroutines.Continuation
interface CustomPracticeNetworkingInput {

    suspend fun generateAiContent(str: String, aiTabLayoutItemType: AiTabLayoutItemType): Any
    suspend fun getAiContentSearchPrompts(): Any
    suspend fun getAiSearchHistory(i: Int): Any
    suspend fun getLastGeneratedAiContent(): Any
}
