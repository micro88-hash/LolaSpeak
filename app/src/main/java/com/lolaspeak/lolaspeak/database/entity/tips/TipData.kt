package com.lolaspeak.lolaspeak.database.entity.tips

import com.lolaspeak.lolaspeak.database.entity.practice.SegmentData

data class TipData(
    val duration: Float,
    val id: Int,
    val name: String,
    val timeline: List<SegmentData>,
    val video: String?
)
