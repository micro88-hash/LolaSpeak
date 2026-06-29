package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class FreeSpeakingProgressResponse(
    @SerializedName("ai_task_completed")
    val aiTaskCompleted: Boolean,
    val available: Boolean,
    @SerializedName("avg_cefr")
    val averageLevel: String,
    val completed: Boolean,
    val message: FreeSpeakingChatMessage,
    @SerializedName("nativeness_percent")
    val nativeness: Float,
    @SerializedName("quality_avg")
    val quality: Float,
    val task: String,
    @SerializedName("task_translate")
    val taskTranslation: String,
    @SerializedName("total_tasks")
    val totalTasks: Int,
    @SerializedName("total_tasks_completed")
    val totalTasksCompleted: Int,
    @SerializedName("words_spoken")
    val wordsSpoken: Integer
)
