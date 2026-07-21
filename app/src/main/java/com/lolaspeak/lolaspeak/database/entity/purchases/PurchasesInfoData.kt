package com.lolaspeak.lolaspeak.database.entity.purchases

import androidx.room.ColumnInfo

data class PurchasesInfoData(
    @ColumnInfo("discount_expiration_date")
    val discountExpirationDate: Long?,
    @ColumnInfo("is_able_to_get_discount_after_trial")
    val isAbleToGetDiscountAfterTrial: Boolean,
    @ColumnInfo("is_subscribed")
    val isSubscribed: Boolean,
    @ColumnInfo("winback_discount_expiration_date")
    val winBackDiscountExpirationDate: Long?
)
