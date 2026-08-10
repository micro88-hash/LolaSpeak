package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingProgramItem(
    val available: Boolean,
    val description: String?,
    val goalsCount: Int,
    val id: Int,
    val image: String?,
    val locked: Boolean,
    val maxUsersPhraseCount: Int?,
    val progress: FreeSpeakingItemProgress?,
    val smallImage: String?,
    val smallestImage: String?
)
