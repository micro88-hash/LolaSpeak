package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemProgress

data class GeneratedAiChatItem(
    val description: String,
    val goalsCount: Int,
    val id: Int,
    val image: String?,
    val isAiTask: Boolean,
    val maxUsersPhraseCount: Int?,
    val progress: FreeSpeakingItemProgress?,
    val showFirst: Boolean,
    val smallImage: String?,
    val smallestImage: String?,
    val tasksCount: Int
)
