package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgress

data class EpisodeInfoProgress(
    val pronunciationQuality: Float?,
    val tipsPassed: Int?,
    val trainingQuality: Float?,
    val oscarQuality: Float?,
    val segmentsProgress: List<SegmentProgress>?
)
