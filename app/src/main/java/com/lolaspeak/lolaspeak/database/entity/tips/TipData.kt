package com.lolaspeak.lolaspeak.database.entity.tips

import com.lolaspeak.lolaspeak.database.entity.practice.SegmentData

data class TipData(
    val id: Int,
    val name: String,
    val duration: Float,
    val video: String?,
    val timeline: List<SegmentData>
)
