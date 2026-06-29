package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsStatisticItem(
    val amount: Int,
    @SerializedName("total_amount")
    val totalAmount: Int
)
