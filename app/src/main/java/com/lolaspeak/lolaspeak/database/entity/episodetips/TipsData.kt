package com.lolaspeak.lolaspeak.database.entity.episodetips

import com.lolaspeak.lolaspeak.database.entity.tips.TipData

data class TipsData(
    val episodeName: String? = null,
    val tips: List<TipData>,
    val nextVideo: TipsNextVideo? = null
)
