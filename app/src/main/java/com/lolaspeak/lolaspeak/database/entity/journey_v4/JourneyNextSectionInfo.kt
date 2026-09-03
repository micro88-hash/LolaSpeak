package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Entity
import androidx.room.PrimaryKey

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
