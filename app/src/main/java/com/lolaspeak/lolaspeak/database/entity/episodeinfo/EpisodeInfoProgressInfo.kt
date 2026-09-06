package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeProgress
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress

@Entity(
    tableName = "episode_info_progress_info",
    indices = [
        Index(value = ["episodeId"], unique = true)
    ]
)
data class EpisodeInfoProgressInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val episodeId: Int,
    val pronunciationQuality: Float? = 0f,
    val tipsPassed: Int,
    val trainingQuality: Float? = 0f,
    val oscarQuality: Float? = 0f,
    val journeyUnitId: Int? = null,
)

fun EpisodeInfoProgressInfo.toEpisodePreviewProgressEntity() = EpisodePreviewProgress(
    trainingQuality = trainingQuality,
    oscarQuality = oscarQuality,
    tipsPassed = tipsPassed,
    pronunciationQuality = pronunciationQuality
)
