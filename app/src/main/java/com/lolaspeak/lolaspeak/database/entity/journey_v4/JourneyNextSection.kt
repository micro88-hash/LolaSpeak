package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo

data class JourneyNextSection(
    val description: String?,
    val id: Int,
    val image: String?,
    val name: String,
    @ColumnInfo("number_of_items")
    val numberOfItems: Int,
    val position: Int
)
