package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgress

data class EpisodeInfoProgress(
    val oscarQuality: Float?,
    val pronunciationQuality: Float?,
    val segmentsProgress: List<SegmentProgress>?,
    val tipsPassed: Int?,
    val trainingQuality: Float?
)
