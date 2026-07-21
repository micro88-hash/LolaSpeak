package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class LoscarAwardItem(
    @ColumnInfo("completed_episodes_count")
    val completedEpisodesCount: Int,
    @ColumnInfo("course_id")
    val courseId: Int,
    @ColumnInfo("episodes_count")
    val episodesCount: Int,
    @ColumnInfo("title_image")
    val titleImage: String?
)
