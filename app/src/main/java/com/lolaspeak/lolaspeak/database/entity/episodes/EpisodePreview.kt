package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.ColumnInfo

data class EpisodePreview(
    val available: Boolean,
    val cover: String?,
    val duration: Float,
    val id: Int,
    val name: String,
    val progress: EpisodePreviewProgress?,
    @ColumnInfo("tips_count")
    val tipsCount: Int
)
