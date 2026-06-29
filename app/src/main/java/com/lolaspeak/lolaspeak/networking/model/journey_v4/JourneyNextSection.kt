package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class JourneyNextSection(
    val description: String,
    val id: Int,
    val image: String,
    val name: String,
    @SerializedName("number_of_items")
    val numberOfItems: Int,
    val position: Int
)
