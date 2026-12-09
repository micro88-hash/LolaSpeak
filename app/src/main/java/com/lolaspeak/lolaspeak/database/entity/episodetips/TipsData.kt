package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Embedded
import androidx.room.Relation

data class TipsData(
    @Embedded
    val tipsData: TipsDataInfo,
    @Relation(
        entity = TipDataInfoInfo::class,
        parentColumn = "id",
        entityColumn = "tipId"
    )
    val tips: List<TipDataInfo> = emptyList(),
)