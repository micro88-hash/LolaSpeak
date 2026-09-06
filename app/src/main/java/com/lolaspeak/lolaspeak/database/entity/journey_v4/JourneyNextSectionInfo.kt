package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection

@Entity(tableName = "journey_next_section_info")
data class JourneyNextSectionInfo(
    @PrimaryKey
    val id: Int,
    val sectionId: Int,
    val name: String,
    val position: Int,
    val image: String? = "",
    val description: String? = "",
    val numberOfItems: Int
)

fun JourneyNextSectionInfo.toJourneyNextSectionInfoModel() =
    JourneyNextSection(
        id = id,
        name = name,
        position = position,
        image = image,
        description = description,
        numberOfItems = numberOfItems
    )