package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import com.lolaspeak.lolaspeak.database.entity.tips.TipData

data class Struggle(
    val id: Int,
    val image: String?,
    val title: String,
    val watchVideo: TipData
)
