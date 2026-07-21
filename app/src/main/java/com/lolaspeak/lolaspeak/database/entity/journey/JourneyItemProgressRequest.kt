package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.ColumnInfo

data class JourneyItemProgressRequest(
    @ColumnInfo("item_id")
    val itemId: Int,
    @ColumnInfo("include_tips")
    val includeTips: Boolean
)
