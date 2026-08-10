package com.lolaspeak.lolaspeak.database.entity.practice


data class SegmentProgress(
    val segmentId: Int,
    var file: String? = null,
    var recognizedText: String = "",
    val quality: Float = 0f,
)
