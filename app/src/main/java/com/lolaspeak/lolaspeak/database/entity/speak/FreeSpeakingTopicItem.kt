package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingTopicItem(
    val id: Int,
    val image: String?,
    val smallImage: String?,
    val smallestImage: String?,
    val description: String?,
    val maxUsersPhraseCount: Int?,
    val goalsCount: Int,
    val showFirst: Boolean,
    val progress: FreeSpeakingItemProgress?
)
