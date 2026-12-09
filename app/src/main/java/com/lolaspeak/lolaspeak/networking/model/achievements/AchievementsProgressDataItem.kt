package com.lolaspeak.lolaspeak.networking.model.achievements

import com.google.gson.annotations.SerializedName

data class AchievementsProgressDataItem(
    val id: Int,
    val amount: Int,
    val image: String?,
    @SerializedName("share_image")
    val shareImage: String?,
    val level: Int,
    val progress: Int,
    val type: String
)
