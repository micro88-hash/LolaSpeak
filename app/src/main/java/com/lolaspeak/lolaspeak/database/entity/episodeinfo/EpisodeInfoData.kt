package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.ColumnInfo

data class EpisodeInfoData(
    @ColumnInfo("course_id")
    val courseId: Int,
    @ColumnInfo("course_title")
    val courseTitle: String,
    val id: Int,
    val name: String,
    val progress: EpisodeInfoProgress?,
    @ColumnInfo("tips_count")
    val tipsCount: Int
)
