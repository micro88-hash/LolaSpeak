package com.lolaspeak.lolaspeak.networking.model.gift

import com.google.gson.annotations.SerializedName

data class GiftCodeActivationResponse(
    val result: Boolean,
    @SerializedName("total_month")
    val totalMonths: Int
)
