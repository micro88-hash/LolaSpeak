package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo

data class JourneyItemTypesResponse(
    val data: List<JourneyItemTypeData>,
    @ColumnInfo("min_available_item_types")
    val minAvailableItemTypes: Int
)
