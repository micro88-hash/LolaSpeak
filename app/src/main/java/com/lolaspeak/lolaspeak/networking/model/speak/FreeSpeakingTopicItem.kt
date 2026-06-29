package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class FreeSpeakingTopicItem(
    val description: String,
    @SerializedName("goals_count")
    val goalsCount: Int,
    val id: Int,
    val image: String,
    @SerializedName("max_users_phrase_count")
    val maxUsersPhraseCount: Integer,
    val progress: FreeSpeakingItemProgress,
    @SerializedName("show_first")
    val showFirst: Boolean,
    @SerializedName("small_image")
    val smallImage: String,
    @SerializedName("smallest_image")
    val smallestImage: String
)
