package com.lolaspeak.lolaspeak.database.entity.episodetips

import com.lolaspeak.lolaspeak.database.entity.tips.TipData

data class TipsData(
    val episodeName: String? = null,
    val nextVideo: TipsNextVideo? = null,
    val tips: List<TipData>
)
