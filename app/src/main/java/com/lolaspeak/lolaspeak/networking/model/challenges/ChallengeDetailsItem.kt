package com.lolaspeak.lolaspeak.networking.model.challenges

import com.google.gson.annotations.SerializedName

data class ChallengeDetailsItem(
    val cover: String?,
    val description: String?,
    val id: Int,
    val title: String,
    val position: Int,
    val progress: Float,
    val available: Boolean,
    @SerializedName("available_at")
    val availableAt: Long?
)
