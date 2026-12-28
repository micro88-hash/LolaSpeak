package com.lolaspeak.lolaspeak.networking.model.gift

import com.google.gson.annotations.SerializedName

data class GiftPurchase(
    val code: String,
    @SerializedName("total_month")
    val totalMonths: Int,
    val activated: Boolean
)
