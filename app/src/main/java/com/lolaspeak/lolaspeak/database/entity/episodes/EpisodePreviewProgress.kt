package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.ColumnInfo

data class EpisodePreviewProgress(
    @ColumnInfo("oscar_quality")
    val oscarQuality: Float?,
    @ColumnInfo("pronunciation_quality")
    val pronunciationQuality: Float?,
    @ColumnInfo("tips_passed")
    val tipsPassed: Int,
    @ColumnInfo("training_quality")
    val trainingQuality: Float?
)
