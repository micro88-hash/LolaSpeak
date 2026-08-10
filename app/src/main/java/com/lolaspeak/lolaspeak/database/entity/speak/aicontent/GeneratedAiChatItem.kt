package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemProgress

data class GeneratedAiChatItem(
    val id: Int,
    val image: String?,
    val smallImage: String?,
    val smallestImage: String?,
    val description: String,
    val maxUsersPhraseCount: Int?,
    val isAiTask: Boolean,
    val goalsCount: Int,
    val showFirst: Boolean,
    val progress: FreeSpeakingItemProgress?,
    val tasksCount: Int
)
