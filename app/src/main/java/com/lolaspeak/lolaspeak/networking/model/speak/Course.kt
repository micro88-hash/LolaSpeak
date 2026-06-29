package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class Course(
    val available: Boolean,
    @SerializedName("available_for_free")
    val availableForFree: Boolean,
    val completed: Boolean,
    @SerializedName("completed_episodes_count")
    val completedEpisodesCount: Int,
    @SerializedName("cover_image")
    val coverImage: String,
    @SerializedName("episodes_count")
    val episodesCount: Int,
    @SerializedName("has_loscar")
    val hasLoscar: Boolean,
    val id: Int,
    @SerializedName("title_image")
    val titleImage: String
)
