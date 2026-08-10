package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingTopicItem(
    val description: String?,
    val goalsCount: Int,
    val id: Int,
    val image: String?,
    val maxUsersPhraseCount: Int?,
    val progress: FreeSpeakingItemProgress?,
    val showFirst: Boolean,
    val smallImage: String?,
    val smallestImage: String?
)
