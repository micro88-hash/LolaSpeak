package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Embedded
import androidx.room.Relation

data class TipDataInfo(
    @Embedded
    val tipDataInfo: TipDataInfoInfo,
    @Relation(
        entity = TipSegmentDataInfoInfo::class,
        parentColumn = "episodeId",
        entityColumn = "episodeId"
    )
    val timeLine: List<TipSegmentDataInfo>
)
