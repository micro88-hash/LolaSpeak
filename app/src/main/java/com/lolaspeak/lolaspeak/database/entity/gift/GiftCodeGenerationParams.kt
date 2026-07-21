package com.lolaspeak.lolaspeak.database.entity.gift

import androidx.room.ColumnInfo

data class GiftCodeGenerationParams(
    @ColumnInfo("total_month")
    val totalMonths: Int,
    @ColumnInfo("promo_id")
    val promoId: Int?
)
