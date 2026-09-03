package com.lolaspeak.lolaspeak.database.entity.journey_v4

import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfo

data class JourneySectionsDataInfo(
    val currentSection: JourneySectionInfo,
    val nextSection: JourneyNextSectionInfo,
    val itemTypesDisablingAllowed: JourneySectionsDataInfoAllowed
)
