package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo

data class ChatFeedbackRequestData(
    @ColumnInfo("chat")
    val chatId: Int,
    val text: String?,
    val rate: Int?,
    @ColumnInfo("english_level")
    val englishLevel: String?,
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
