package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnit
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnitItem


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

fun JourneyUnitInfo.toJourneyUnitInfoModel(items: List<JourneyUnitItem>) =
    JourneyUnit(
        id = journeyUnitInfo.id,
        name = journeyUnitInfo.name,
        completed = journeyUnitInfo.completed,
        items = items
    )