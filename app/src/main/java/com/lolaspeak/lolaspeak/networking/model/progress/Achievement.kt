package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class Achievement(
    val amount: Int,
    @SerializedName("big_image")
    val bigImage: String,
    val id: Int,
    val image: String,
    @SerializedName("share_image")
    val shareImage: String,
    val state: String,
    @SerializedName("total_amount")
    val totalAmount: Int
)
