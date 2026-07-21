package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class Course(
    val available: Boolean,
    @ColumnInfo("available_for_free")
    val availableForFree: Boolean,
    val completed: Boolean,
    @ColumnInfo("completed_episodes_count")
    val completedEpisodesCount: Int,
    @ColumnInfo("cover_image")
    val coverImage: String?,
    @ColumnInfo("episodes_count")
    val episodesCount: Int,
    @ColumnInfo("has_loscar")
    val hasLoscar: Boolean,
    val id: Int,
    @ColumnInfo("title_image")
    val titleImage: String?
)
