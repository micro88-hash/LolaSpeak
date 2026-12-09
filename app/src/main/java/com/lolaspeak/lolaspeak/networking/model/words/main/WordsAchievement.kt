package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsAchievement(
    val id: Int,
    val image: String?,
    @SerializedName("share_image")
    val shareImage: String?,
    @SerializedName("big_image")
    val bigImage: String?,
    val state: String,
    @SerializedName("total_amount")
    val totalAmount: Int,
    @SerializedName("in_progress_amount")
    val inProgressAmount: Int,
    @SerializedName("completed_amount")
    val completedAmount: Int
)
