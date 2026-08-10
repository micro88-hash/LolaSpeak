package com.lolaspeak.lolaspeak.database.entity.notifications

import com.lolaspeak.lolaspeak.database.entity.streak.StreakData

data class NotificationInfo(
    val itemId: Int,
    val title: String,
    val type: String,
    val notificationTime: String?,
    val notificationEnabled: Boolean,
    val numberOfFreezes: Int,
    val streaks: List<StreakData>
)
