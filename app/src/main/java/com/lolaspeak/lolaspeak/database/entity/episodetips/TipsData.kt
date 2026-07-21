package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.tips.TipData

data class TipsData(
    val episodeName: String? = null,
    @ColumnInfo("next_video")
    val nextVideo: TipsNextVideo? = null,
    val tips: List<TipData>
)
