package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsAchievement(
    @SerializedName("big_image")
    val bigImage: String,
    @SerializedName("completed_amount")
    val completedAmount: Int,
    val id: Int,
    val image: String,
    @SerializedName("in_progress_amount")
    val inProgressAmount: Int,
    @SerializedName("share_image")
    val shareImage: String,
    val state: String,
    @SerializedName("total_amount")
    val totalAmount: Int
)
