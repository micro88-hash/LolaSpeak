package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "episode_info")
data class EpisodeInfo(
    @PrimaryKey
    val id: Int,
    val courseId: Int,              // added for relation with courseInfo
    val name: String,
    val duration: Float,
    val cover: String?,
    val tipsCount: Int,
    val available: Boolean
)
