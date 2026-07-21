package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgress

data class EpisodeInfoProgress(
    @ColumnInfo("oscar_quality")
    val oscarQuality: Float?,
    @ColumnInfo("pronunciation_quality")
    val pronunciationQuality: Float?,
    @ColumnInfo("segments_progress")
    val segmentsProgress: List<SegmentProgress>?,
    @ColumnInfo("tips_passed")
    val tipsPassed: Int?,
    @ColumnInfo("training_quality")
    val trainingQuality: Float?
)
