package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Embedded
import androidx.room.Relation


data class JourneyUnitInfo(
    @Embedded
    val journeyUnitInfo: JourneyUnitInfoInfo,

    @Relation(
        entity = JourneyUnitItemInfo::class,
        parentColumn = "id",
        entityColumn = "unitId"
    )
    val items: List<JourneyUnitItemInfo> = emptyList()
)