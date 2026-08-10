package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class FreeSpeakingChatDetails(
    val messages: List<FreeSpeakingChatMessage>,
    val task: String?,
    val taskTranslation: String?,
    val chatId: Int,
    val totalTasks: Int,
    val totalTasksCompleted: Int,
    val isNew: Boolean,
    val completed: Boolean,
    val voiceType: String?,
    val description: String?,
    val maxUsersPhraseCount: Int?,
    val image: String?,
    val smallImage: String?,
    val smallestImage: String?
)
