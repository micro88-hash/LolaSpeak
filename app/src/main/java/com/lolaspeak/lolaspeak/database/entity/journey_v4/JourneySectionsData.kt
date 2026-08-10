package com.lolaspeak.lolaspeak.database.entity.journey_v4

import com.lolaspeak.lolaspeak.database.entity.journey.JourneySection

data class JourneySectionsData(
    val currentSection: JourneySection,
    val nextSection: JourneyNextSection,
    val itemTypesDisablingAllowed: Boolean
)
