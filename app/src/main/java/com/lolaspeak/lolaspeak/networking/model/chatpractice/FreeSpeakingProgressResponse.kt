package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class FreeSpeakingProgressResponse(
    val completed: Boolean,
    val task: String?,
    @SerializedName("task_translate")
    val taskTranslation: String?,
    @SerializedName("total_tasks")
    val totalTasks: Int,
    @SerializedName("total_tasks_completed")
    val totalTasksCompleted: Int,
    @SerializedName("ai_task_completed")
    val aiTaskCompleted: Boolean,
    @SerializedName("quality_avg")
    val quality: Float?,
    @SerializedName("words_spoken")
    val wordsSpoken: Int?,
    val message: FreeSpeakingChatMessage?,
    val available: Boolean?,
    @SerializedName("nativeness_percent")
    val nativeness: Float?,
    @SerializedName("avg_cefr")
    val averageLevel: String?
)
