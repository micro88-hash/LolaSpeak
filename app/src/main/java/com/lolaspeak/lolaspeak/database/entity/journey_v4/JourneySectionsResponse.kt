package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo

data class JourneySectionsResponse(
    @ColumnInfo("journey_sections")
    val journeySections: List<JourneySectionsItem>
)
