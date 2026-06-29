package com.lolaspeak.lolaspeak.networking.model.notifications

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import java.util.List
data class NotificationInfo(
    @SerializedName("id")
    val itemId: Int,
    @SerializedName("notification_enabled")
    val notificationEnabled: Boolean,
    @SerializedName("notification_time")
    val notificationTime: String,
    @SerializedName("number_of_freezes")
    val numberOfFreezes: Int,
    val streaks: List<StreakData>,
    val title: String,
    val type: String
)
