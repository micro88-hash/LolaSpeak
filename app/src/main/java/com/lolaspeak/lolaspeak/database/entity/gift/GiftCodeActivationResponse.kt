package com.lolaspeak.lolaspeak.database.entity.gift

import androidx.room.ColumnInfo

data class GiftCodeActivationResponse(
    val result: Boolean,
    @ColumnInfo("total_month")
    val totalMonths: Int
)
