package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class FreeSpeakingChatDetails(
    @ColumnInfo("chat_id")
    val chatId: Int,
    val completed: Boolean,
    val description: String?,
    val image: String?,
    @ColumnInfo("is_new")
    val isNew: Boolean,
    @ColumnInfo("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    val messages: List<FreeSpeakingChatMessage>,
    @ColumnInfo("small_image")
    val smallImage: String?,
    @ColumnInfo("smallest_image")
    val smallestImage: String?,
    val task: String?,
    @ColumnInfo("task_translate")
    val taskTranslation: String?,
    @ColumnInfo("total_tasks")
    val totalTasks: Int,
    @ColumnInfo("total_tasks_completed")
    val totalTasksCompleted: Int,
    @ColumnInfo("voice_type")
    val voiceType: String?
)
