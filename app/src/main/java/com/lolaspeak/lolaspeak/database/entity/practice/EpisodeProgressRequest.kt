package com.lolaspeak.lolaspeak.database.entity.practice


data class EpisodeProgressRequest(
    val episodeID: Int,
    val trainingQuality: Float? = null,
    val oscarQuality: Float? = null,
    val segmentProgressList: List<SegmentProgress>? = null,
    val journeyUnitId: Int? = null,
)
