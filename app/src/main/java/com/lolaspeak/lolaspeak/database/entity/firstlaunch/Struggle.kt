package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import com.lolaspeak.lolaspeak.database.entity.episodetips.TipDataInfo

data class Struggle(
    val id: Int,
    val title: String,
    val image: String?,
    val watchVideo: TipDataInfo
)
