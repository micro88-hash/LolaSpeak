package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnit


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
fun JourneySectionInfo.toJourneySectionInfoModel(units: List<JourneyUnit>) =
    JourneySection(
        id = journeySectionInfo.id,
        name = journeySectionInfo.name,
        position = journeySectionInfo.position,
        image = journeySectionInfo.image,
        units = units
    )