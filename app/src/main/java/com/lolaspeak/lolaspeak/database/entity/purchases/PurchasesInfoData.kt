package com.lolaspeak.lolaspeak.database.entity.purchases


data class PurchasesInfoData(
    val isSubscribed: Boolean,
    val isAbleToGetDiscountAfterTrial: Boolean,
    val discountExpirationDate: Long?,
    val winBackDiscountExpirationDate: Long?
)
