package com.lolaspeak.lolaspeak.networking.model.gift

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GiftCodeActivationResponse(
    val result: Boolean,
    @SerializedName("total_month")
    val totalMonths: Int
)
