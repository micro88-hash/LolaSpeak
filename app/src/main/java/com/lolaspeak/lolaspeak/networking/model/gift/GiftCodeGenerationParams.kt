package com.lolaspeak.lolaspeak.networking.model.gift

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GiftCodeGenerationParams(
    @SerializedName("promo_id")
    val promoId: Integer,
    @SerializedName("total_month")
    val totalMonths: Int
)
