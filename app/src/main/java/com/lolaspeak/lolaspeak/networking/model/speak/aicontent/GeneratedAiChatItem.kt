package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress

data class GeneratedAiChatItem(
    val id: Int,
    val image: String?,
    @SerializedName("small_image")
    val smallImage: String?,
    @SerializedName("smallest_image")
    val smallestImage: String?,
    val description: String,
    @SerializedName("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    @SerializedName("is_ai_task")
    val isAiTask: Boolean,
    @SerializedName("goals_count")
    val goalsCount: Int,
    @SerializedName("show_first")
    val showFirst: Boolean,
    val progress: FreeSpeakingItemProgress?,
    @SerializedName("tasks_count")
    val tasksCount: Int
)
