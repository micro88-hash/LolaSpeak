package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Embedded
import androidx.room.Relation


data class JourneySectionInfo(
    @Embedded
    val journeySectionInfo: JourneySectionInfoInfo,

    @Relation(
        entity = JourneyUnitInfoInfo::class,
        parentColumn = "id",
        entityColumn = "sectionId"
    )
    val units: List<JourneyUnitInfo> = emptyList()
)
