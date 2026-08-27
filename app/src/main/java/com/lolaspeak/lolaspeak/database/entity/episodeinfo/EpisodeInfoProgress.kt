package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgress

@Entity(tableName = "episode_info_progress")
data class EpisodeInfoProgress(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "episode_id")
    val episodeId: Int,
    @ColumnInfo(name = "pronunciation_quality")
    val pronunciationQuality: Float?,
    @ColumnInfo(name = "tips_passed")
    val tipsPassed: Int?,
    @ColumnInfo(name = "training_quality")
    val trainingQuality: Float?,
    @ColumnInfo(name = "oscar_quality")
    val oscarQuality: Float?,
    @ColumnInfo(name = "segments_progress")
    val segmentsProgress: List<SegmentProgress>?,
)
