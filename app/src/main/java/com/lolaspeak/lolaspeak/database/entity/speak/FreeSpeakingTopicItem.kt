package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class FreeSpeakingTopicItem(
    val description: String?,
    @ColumnInfo("goals_count")
    val goalsCount: Int,
    val id: Int,
    val image: String?,
    @ColumnInfo("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    val progress: FreeSpeakingItemProgress?,
    @ColumnInfo("show_first")
    val showFirst: Boolean,
    @ColumnInfo("small_image")
    val smallImage: String?,
    @ColumnInfo("smallest_image")
    val smallestImage: String?
)
