package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo

data class UniversalFeedbackRequestData(
    val reasons: List<String>,
    val text: String,
    val rate: Int,
    @ColumnInfo("item_id")
    val itemId: Int,
    @ColumnInfo("container_id")
    val containerId: Int?,
    @ColumnInfo("os_version")
    val osVersion: String,
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("device_model")
    val deviceModel: String,
    val kind: String,
    val platform: String = "ANDROID",
)
