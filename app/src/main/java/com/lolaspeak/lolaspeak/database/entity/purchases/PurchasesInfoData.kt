package com.lolaspeak.lolaspeak.database.entity.purchases


data class PurchasesInfoData(
    val discountExpirationDate: Long?,
    val isAbleToGetDiscountAfterTrial: Boolean,
    val isSubscribed: Boolean,
    val winBackDiscountExpirationDate: Long?
)
