package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress
data class GeneratedAiChatItem(
    val description: String,
    @SerializedName("goals_count")
    val goalsCount: Int,
    val id: Int,
    val image: String,
    @SerializedName("is_ai_task")
    val isAiTask: Boolean,
    @SerializedName("max_users_phrase_count")
    val maxUsersPhraseCount: Integer,
    val progress: FreeSpeakingItemProgress,
    @SerializedName("show_first")
    val showFirst: Boolean,
    @SerializedName("small_image")
    val smallImage: String,
    @SerializedName("smallest_image")
    val smallestImage: String,
    @SerializedName("tasks_count")
    val tasksCount: Int
)
