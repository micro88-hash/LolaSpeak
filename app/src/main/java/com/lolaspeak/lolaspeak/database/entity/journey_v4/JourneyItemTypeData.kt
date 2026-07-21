package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo

data class JourneyItemTypeData(
    @ColumnInfo("item_type")
    val itemType: String,
    val disabled: Boolean
)
