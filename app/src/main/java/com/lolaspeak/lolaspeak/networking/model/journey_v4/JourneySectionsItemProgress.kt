package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.google.gson.annotations.SerializedName

data class JourneySectionsItemProgress(
    val total: Int,
    val completed: Int,
    @SerializedName("is_completed")
    val isCompleted: Boolean
)
