package com.lolaspeak.lolaspeak.database.entity.notifications

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.streak.StreakData

data class NotificationInfo(
    @ColumnInfo("id")
    val itemId: Int,
    @ColumnInfo("notification_enabled")
    val notificationEnabled: Boolean,
    @ColumnInfo("notification_time")
    val notificationTime: String?,
    @ColumnInfo("number_of_freezes")
    val numberOfFreezes: Int,
    val streaks: List<StreakData>,
    val title: String,
    val type: String
)
