package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class FreeSpeakingProgressResponse(
    @ColumnInfo("ai_task_completed")
    val aiTaskCompleted: Boolean,
    val available: Boolean?,
    @ColumnInfo("avg_cefr")
    val averageLevel: String?,
    val completed: Boolean,
    val message: FreeSpeakingChatMessage?,
    @ColumnInfo("nativeness_percent")
    val nativeness: Float?,
    @ColumnInfo("quality_avg")
    val quality: Float?,
    val task: String?,
    @ColumnInfo("task_translate")
    val taskTranslation: String?,
    @ColumnInfo("total_tasks")
    val totalTasks: Int,
    @ColumnInfo("total_tasks_completed")
    val totalTasksCompleted: Int,
    @ColumnInfo("words_spoken")
    val wordsSpoken: Int?
)
