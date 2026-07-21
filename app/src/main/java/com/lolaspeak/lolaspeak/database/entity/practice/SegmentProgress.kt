package com.lolaspeak.lolaspeak.database.entity.practice

import androidx.room.ColumnInfo

data class SegmentProgress(
    @ColumnInfo("segment_id")
    val segmentId: Int,
    var file: String? = null,
    @ColumnInfo("recognized_text")
    var recognizedText: String = "",
    val quality: Float = 0f,
)
