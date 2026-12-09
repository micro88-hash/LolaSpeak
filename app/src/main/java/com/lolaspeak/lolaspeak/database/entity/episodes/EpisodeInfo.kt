package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress

@Entity(
    tableName = "episode_info",
    indices = [Index("courseId")]
)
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

fun EpisodeInfo.toEpisodePreviewEntity(progress: EpisodePreviewProgress?) = EpisodePreview(
    id = id,
    name = name,
    duration = duration,
    cover = cover,
    tipsCount = tipsCount,
    progress = progress,
    available = available
)
