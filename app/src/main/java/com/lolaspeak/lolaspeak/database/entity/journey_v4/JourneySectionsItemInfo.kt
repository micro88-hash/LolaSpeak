package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem


data class JourneySectionsItemInfo(
    @Embedded
    val sectionInfo: JourneySectionsItemInfoInfo,
    @Relation(
        parentColumn = "sectionId",
        entityColumn = "id"
    )
    val progress: JourneySectionsItemInfoProgress
)
fun JourneySectionsItemInfo.toJourneySectionsItemInfoModel() =
    JourneySectionsItem(
        id = sectionInfo.sectionId,
        name = sectionInfo.name,
        position = sectionInfo.position,
        image = sectionInfo.image,
        description = sectionInfo.description,
        progress = progress.toJourneySectionsItemInfoProgressModel()
    )
