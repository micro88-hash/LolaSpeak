package com.lolaspeak.lolaspeak.database.entity.tips

import androidx.room.ColumnInfo

data class TipsProgressRequestData(
    @ColumnInfo("tip")
    val tipId: Int,
    val completed: Boolean,
    @ColumnInfo("journey_unit")
    val journeyUnitId: Int?
)
