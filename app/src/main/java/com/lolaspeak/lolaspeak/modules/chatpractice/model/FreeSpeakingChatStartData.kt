package com.lolaspeak.lolaspeak.modules.chatpractice.model

data class FreeSpeakingChatStartData(
    val chatId: Int,
    val partnerName: String,
    val isNew: Boolean,
    val completed: Boolean,
    val messages: List<ChatMessageItem>,
    val nextPhrase: NextPhraseItem,
    val localTTSVoiceType: ChatVoiceType,
    val description: String,
    val maxUsersPhraseCount: Int,
    val task: FreeSpeakingTask,
    val totalTasks: Int,
    val completedTasks: Int
)
