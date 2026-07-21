package com.lolaspeak.lolaspeak.database.entity.practice

import androidx.room.ColumnInfo

data class EpisodeProgressRequest(
    @ColumnInfo("episode")
    val episodeID: Int,
    @ColumnInfo("training_quality")
    val trainingQuality: Float? = null,
    @ColumnInfo("oscar_quality")
    val oscarQuality: Float? = null,
    @ColumnInfo("segments_progress")
    val segmentProgressList: List<SegmentProgress>? = null,
    @ColumnInfo("journey_unit")
    val journeyUnitId: Int? = null,
)
