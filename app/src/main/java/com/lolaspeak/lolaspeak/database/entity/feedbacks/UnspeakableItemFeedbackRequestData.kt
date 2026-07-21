package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo

data class UnspeakableItemFeedbackRequestData(
    val pack: Int?,
    val words: List<Int>?,
    val rate: Int?,
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
