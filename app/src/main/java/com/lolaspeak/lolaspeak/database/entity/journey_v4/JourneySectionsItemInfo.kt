package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Embedded
import androidx.room.Relation


data class JourneySectionsItemInfo(
    @Embedded
    val sectionInfo: JourneySectionsItemInfoInfo,
    @Relation(
        parentColumn = "sectionId",
        entityColumn = "id"
    )
    val progress: JourneySectionsItemInfoProgress
)
