package com.lolaspeak.lolaspeak.networking.model.recent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.gson.annotations.SerializedName
data class RecentItem(
    val available: Boolean,
    val cover: String,
    @SerializedName("date_time")
    val dateTime: String,
    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    val itemId: Int,
    @SerializedName("kind_of_recent")
    val kindOfRecent: String,
    @SerializedName("secondary_title")
    val secondaryTitle: String,
    val title: String
)
