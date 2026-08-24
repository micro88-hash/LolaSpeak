package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress

@Entity(tableName = "episode_progress")
data class EpisodeProgress(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val episodeId: Int,                 // added for relation with EpisodeInfo
    val trainingQuality: Float?,
    val oscarQuality: Float?,
    val tipsPassed: Int,
    val pronunciationQuality: Float?
)

fun EpisodeProgress.toEpisodePreviewProgressEntity() = EpisodePreviewProgress(
    trainingQuality = trainingQuality,
    oscarQuality = oscarQuality,
    tipsPassed = tipsPassed,
    pronunciationQuality = pronunciationQuality
)
