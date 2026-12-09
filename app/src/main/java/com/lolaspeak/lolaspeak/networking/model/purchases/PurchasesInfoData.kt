package com.lolaspeak.lolaspeak.networking.model.purchases

import com.google.gson.annotations.SerializedName

data class PurchasesInfoData(
    @SerializedName("is_subscribed")
    val isSubscribed: Boolean,
    @SerializedName("is_able_to_get_discount_after_trial")
    val isAbleToGetDiscountAfterTrial: Boolean,
    @SerializedName("discount_expiration_date")
    val discountExpirationDate: Long?,
    @SerializedName("winback_discount_expiration_date")
    val winBackDiscountExpirationDate: Long?
)
