package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class FreeSpeakingChatDetails(
    val chatId: Int,
    val completed: Boolean,
    val description: String?,
    val image: String?,
    val isNew: Boolean,
    val maxUsersPhraseCount: Int?,
    val messages: List<FreeSpeakingChatMessage>,
    val smallImage: String?,
    val smallestImage: String?,
    val task: String?,
    val taskTranslation: String?,
    val totalTasks: Int,
    val totalTasksCompleted: Int,
    val voiceType: String?
)
