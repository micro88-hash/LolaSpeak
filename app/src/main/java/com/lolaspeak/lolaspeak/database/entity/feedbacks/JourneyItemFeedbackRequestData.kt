package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo

data class JourneyItemFeedbackRequestData(
    @ColumnInfo("unit_id")
    val unitId: Int,
    val type: String,
    val rate: Int,
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
