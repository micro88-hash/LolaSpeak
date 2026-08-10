package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class FreeSpeakingChatDetails(
    val messages: List<FreeSpeakingChatMessage>,
    val task: String?,
    @SerializedName("task_translate")
    val taskTranslation: String?,
    @SerializedName("chat_id")
    val chatId: Int,
    @SerializedName("total_tasks")
    val totalTasks: Int,
    @SerializedName("total_tasks_completed")
    val totalTasksCompleted: Int,
    @SerializedName("is_new")
    val isNew: Boolean,
    val completed: Boolean,
    @SerializedName("voice_type")
    val voiceType: String?,
    val description: String?,
    @SerializedName("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    val image: String?,
    @SerializedName("small_image")
    val smallImage: String?,
    @SerializedName("smallest_image")
    val smallestImage: String?
)
