package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.google.gson.annotations.SerializedName

data class JourneyNextSection(
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    val description: String?,
    @SerializedName("number_of_items")
    val numberOfItems: Int
)
