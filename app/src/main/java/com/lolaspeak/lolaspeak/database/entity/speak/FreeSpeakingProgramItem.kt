package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingProgramItem(
    val id: Int,
    val image: String?,
    val smallImage: String?,
    val smallestImage: String?,
    val description: String?,
    val maxUsersPhraseCount: Int?,
    val goalsCount: Int,
    val progress: FreeSpeakingItemProgress?,
    val locked: Boolean,
    val available: Boolean
)
