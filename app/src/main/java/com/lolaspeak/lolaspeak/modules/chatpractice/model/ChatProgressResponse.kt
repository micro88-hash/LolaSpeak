package com.lolaspeak.lolaspeak.modules.chatpractice.model

data class ChatProgressResponse(
    val chatQuality: Float,
    val nextPhrase: NextPhraseItem,
    val messages: List<ChatMessageItem>,
    val freeSpeakingTask: FreeSpeakingTask? = null,
    val currentFreeSpeakingTaskCompleted: Boolean = false,
    val freeSpeakingCompleted: Boolean = false,
    val freeSpeakingTotalTasks: Int = 0,
    val freeSpeakingCompletedTasks: Int = 0,
    val freeSpeakingWordsSpoken: Int = 0,
    val freeSpeakingAvailable: Boolean = false,
    val freeSpeakingNativeness: Float = 0f,
    val freeSpeakingLevel: String = "A1"
)
