package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class FreeSpeakingProgressResponse(
    val aiTaskCompleted: Boolean,
    val available: Boolean?,
    val averageLevel: String?,
    val completed: Boolean,
    val message: FreeSpeakingChatMessage?,
    val nativeness: Float?,
    val quality: Float?,
    val task: String?,
    val taskTranslation: String?,
    val totalTasks: Int,
    val totalTasksCompleted: Int,
    val wordsSpoken: Int?
)
