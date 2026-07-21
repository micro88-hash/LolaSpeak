package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class FreeSpeakingProgramItem(
    val available: Boolean,
    val description: String?,
    @ColumnInfo("goals_count")
    val goalsCount: Int,
    val id: Int,
    val image: String?,
    val locked: Boolean,
    @ColumnInfo("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    val progress: FreeSpeakingItemProgress?,
    @ColumnInfo("small_image")
    val smallImage: String?,
    @ColumnInfo("smallest_image")
    val smallestImage: String?
)
