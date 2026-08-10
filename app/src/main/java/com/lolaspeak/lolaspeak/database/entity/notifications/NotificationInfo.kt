package com.lolaspeak.lolaspeak.database.entity.notifications

import com.lolaspeak.lolaspeak.database.entity.streak.StreakData

data class NotificationInfo(
    val itemId: Int,
    val notificationEnabled: Boolean,
    val notificationTime: String?,
    val numberOfFreezes: Int,
    val streaks: List<StreakData>,
    val title: String,
    val type: String
)
