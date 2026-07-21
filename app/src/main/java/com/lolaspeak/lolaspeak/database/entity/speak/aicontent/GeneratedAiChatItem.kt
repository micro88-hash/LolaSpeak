package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemProgress

data class GeneratedAiChatItem(
    val description: String,
    @ColumnInfo("goals_count")
    val goalsCount: Int,
    val id: Int,
    val image: String?,
    @ColumnInfo("is_ai_task")
    val isAiTask: Boolean,
    @ColumnInfo("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    val progress: FreeSpeakingItemProgress?,
    @ColumnInfo("show_first")
    val showFirst: Boolean,
    @ColumnInfo("small_image")
    val smallImage: String?,
    @ColumnInfo("smallest_image")
    val smallestImage: String?,
    @ColumnInfo("tasks_count")
    val tasksCount: Int
)
