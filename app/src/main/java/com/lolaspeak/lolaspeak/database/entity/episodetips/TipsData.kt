package com.lolaspeak.lolaspeak.database.entity.episodetips

data class TipsData(
    val episodeName: String? = null,
    val tips: List<TipDataInfo>,
    val nextVideo: TipsNextVideo? = null
)
