package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "journey_unit_info_info",
    indices = [Index("sectionId")]
)
class JourneyUnitInfoInfo(
    @PrimaryKey
    val id: Int,
    val sectionId:Int,
    val name: String? = "",
    val completed: Boolean,
)