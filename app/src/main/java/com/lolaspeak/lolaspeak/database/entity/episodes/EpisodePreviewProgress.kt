package com.lolaspeak.lolaspeak.database.entity.episodes


data class EpisodePreviewProgress(
    val trainingQuality: Float?,
    val oscarQuality: Float?,
    val tipsPassed: Int,
    val pronunciationQuality: Float?
)
