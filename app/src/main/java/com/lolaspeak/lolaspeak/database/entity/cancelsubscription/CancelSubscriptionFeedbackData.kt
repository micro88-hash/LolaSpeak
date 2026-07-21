package com.lolaspeak.lolaspeak.database.entity.cancelsubscription

import androidx.room.ColumnInfo

data class CancelSubscriptionFeedbackData(
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("device_model")
    val deviceModel: String,
    @ColumnInfo("os_version")
    val osVersion: String,
    val platform: String = "ANDROID",
    val reasons: List<String>,
    val source: String,
    val text: String
)
