package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class FreeSpeakingProgressResponse(
    val completed: Boolean,
    val task: String?,
    val taskTranslation: String?,
    val totalTasks: Int,
    val totalTasksCompleted: Int,
    val aiTaskCompleted: Boolean,
    val quality: Float?,
    val wordsSpoken: Int?,
    val message: FreeSpeakingChatMessage?,
    val available: Boolean?,
    val nativeness: Float?,
    val averageLevel: String?
)
