package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.PrimaryKey

class JourneySectionsDataInfoAllowed(
    @PrimaryKey
    val id: Int,
    val itemTypesDisablingAllowed: Boolean
)