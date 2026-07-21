package com.lolaspeak.lolaspeak.database.entity.gift

import androidx.room.ColumnInfo

data class GiftPromoListResponse(
    @ColumnInfo("promo")
    val giftPromoList: List<GiftPromo>
)
