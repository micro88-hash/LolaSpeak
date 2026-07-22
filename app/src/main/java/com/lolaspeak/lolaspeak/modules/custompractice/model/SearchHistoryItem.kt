package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse

data class SearchHistoryItem private constructor(
    val position: Int,
    val page: Int,
    val id: Int,
    val ids: List<Int>,
    val image: String,
    val title: String,
    val type: AiContentType,
    val started: Boolean,
    val total: Int,
    val completed: Int,
    val available: Boolean
) {
    companion object {
        fun create(position: Int, page: Int, data: GeneratedAiContentResponse): SearchHistoryItem? {
            val available = data.available
            val contentType = AiContentType.parse(data.contentType)
            val content = data.content ?: return null
            return when (contentType) {
                AiContentType.AI_CHAT -> {
                    val aiChatItem = content.aiChatItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = aiChatItem.id,
                        ids = emptyList(),
                        image = aiChatItem.image ?: "",
                        title = content.title,
                        type = contentType,
                        started = aiChatItem.progress != null,
                        total = aiChatItem.goalsCount,
                        completed = aiChatItem.progress?.goalsPassed ?: 0,
                        available = available
                    )
                }
                AiContentType.PHRASES -> {
                    val item = content.aiPronunciationItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids ?: emptyList(),
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress.total,
                        completed = item.progress.completed,
                        available = available
                    )
                }
                AiContentType.GRAMMAR_EXERCISE -> {
                    val item = content.aiGrammarExerciseItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids ?: emptyList(),
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress.total,
                        completed = if (item.started) item.progress.completed else 0,
                        available = available
                    )
                }
                AiContentType.GRAMMAR_SPEAKING -> {
                    val item = content.aiGrammarSpeakingItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids ?: emptyList(),
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress.total,
                        completed = item.progress.completed,
                        available = available
                    )
                }
                AiContentType.WORDS -> {
                    val item = content.aiWordsItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids ?: emptyList(),
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress.total,
                        completed = if (item.started) item.progress.completed else 0,
                        available = available
                    )
                }
                AiContentType.UNKNOWN -> null
            }
        }
    }
}
