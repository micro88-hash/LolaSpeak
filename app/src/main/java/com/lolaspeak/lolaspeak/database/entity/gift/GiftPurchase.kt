package com.lolaspeak.lolaspeak.database.entity.gift

import androidx.room.ColumnInfo

data class GiftPurchase(
    val code: String,
    @ColumnInfo("total_month")
    val totalMonths: Int,
    val activated: Boolean
)
