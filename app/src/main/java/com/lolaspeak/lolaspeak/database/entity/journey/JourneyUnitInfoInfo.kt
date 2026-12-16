package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.ColumnInfo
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
    /** Order of the unit inside its section, as returned by the API (v12; 0 = order by id). */
    @ColumnInfo(defaultValue = "0")
    val position: Int = 0,
)