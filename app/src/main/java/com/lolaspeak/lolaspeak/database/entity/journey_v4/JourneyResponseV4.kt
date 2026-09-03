package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Embedded
import androidx.room.Relation


data class JourneyResponseV4(
    val journeySections: JourneySectionsDataInfo,
    val journeyResponseInfo: JourneyResponseInfo
)
