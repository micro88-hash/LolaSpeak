package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "episode_info_data_info")
data class EpisodeInfoDataInfo(
    @PrimaryKey
    val episodeId: Int,
    val name: String,
    val courseId: Int,
    val courseTitle: String,
    val tipsCount: Int,
)
