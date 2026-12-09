package com.lolaspeak.lolaspeak.database.entity.journey_v4

import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfo
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsData

data class JourneySectionsDataInfo(
    val currentSection: JourneySectionInfo,
    val nextSection: JourneyNextSectionInfo,
    val itemTypesDisablingAllowed: JourneySectionsDataInfoAllowed
)

fun JourneySectionsDataInfo.toJourneySectionsDataInfoModel(currentSection: JourneySection,
                                                           nextSection: JourneyNextSection,
                                                           itemTypesDisablingAllowed: JourneySectionsDataInfoAllowed)
= JourneySectionsData(
    currentSection = currentSection,
    nextSection = nextSection,
    itemTypesDisablingAllowed = itemTypesDisablingAllowed.itemTypesDisablingAllowed
)
