package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneySection

data class JourneySectionsData(
    @ColumnInfo("current_section")
    val currentSection: JourneySection,
    @ColumnInfo("next_section")
    val nextSection: JourneyNextSection,
    @ColumnInfo("disable_items_allowed")
    val itemTypesDisablingAllowed: Boolean
)
