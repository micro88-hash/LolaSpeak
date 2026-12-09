package com.lolaspeak.lolaspeak.networking.model.progress

import com.google.gson.annotations.SerializedName

data class Achievement(
    val id: Int,
    val amount: Int,
    val image: String?,
    @SerializedName("share_image")
    val shareImage: String?,
    @SerializedName("big_image")
    val bigImage: String?,
    val state: String,
    @SerializedName("total_amount")
    val totalAmount: Int
)
