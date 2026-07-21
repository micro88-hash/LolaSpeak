package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.ColumnInfo

data class JourneySaveItemTypesRequest(
    @ColumnInfo("item_types")
    val itemTypes: List<String>
)
