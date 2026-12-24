package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journey_section_info_info")
class JourneySectionInfoInfo(
    @PrimaryKey
    val id: Int,
    val sectionId: Int,
    val name: String,
    val position: Int,
    val image: String? = "",
    /**
     * English level the section belongs to (BEGINNER / INTERMEDIATE / ADVANCED, schema v12).
     * Every level has its own journey; the local journey engine shows only the user's level.
     * Sections seeded before v12 were the ADVANCED journey.
     */
    @ColumnInfo(defaultValue = "ADVANCED")
    val englishLevel: String = "ADVANCED",
)
