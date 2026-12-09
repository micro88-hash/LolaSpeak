package com.lolaspeak.lolaspeak.networking.model.notifications

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData

data class NotificationInfo(
    @SerializedName("id")
    val itemId: Int,
    val title: String,
    val type: String,
    @SerializedName("notification_time")
    val notificationTime: String?,
    @SerializedName("notification_enabled")
    val notificationEnabled: Boolean,
    @SerializedName("number_of_freezes")
    val numberOfFreezes: Int,
    val streaks: List<StreakData>
)
