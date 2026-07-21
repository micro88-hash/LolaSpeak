package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class NotificationRequest(
    @ColumnInfo("notification_enabled")
    val notificationEnabled: Boolean,
    @ColumnInfo("notification_time")
    val notificationTime: String
)
