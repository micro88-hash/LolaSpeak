package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journey_sections_data_info_allowed")
class JourneySectionsDataInfoAllowed(
    @PrimaryKey
    val id: Int,
    val itemTypesDisablingAllowed: Boolean
)