package com.lolaspeak.lolaspeak.networking.model.purchases

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class PurchasesInfoData(
    @SerializedName("discount_expiration_date")
    val discountExpirationDate: Long,
    @SerializedName("is_able_to_get_discount_after_trial")
    val isAbleToGetDiscountAfterTrial: Boolean,
    @SerializedName("is_subscribed")
    val isSubscribed: Boolean,
    @SerializedName("winback_discount_expiration_date")
    val winBackDiscountExpirationDate: Long
)
