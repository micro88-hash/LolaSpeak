package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "journey_sections_item_info_info",
    indices = [Index(value = ["sectionId", "position"])]
)
class JourneySectionsItemInfoInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val sectionId: Int,
    val name: String,
    val position: Int,
    val image: String? = "",
    val description: String? = ""
)