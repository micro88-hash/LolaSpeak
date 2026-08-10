package com.lolaspeak.lolaspeak.database.entity.feedbacks


data class ChatFeedbackRequestData(
    val chatId: Int,
    val text: String?,
    val rate: Int?,
    val englishLevel: String?,
    val appVersion: String,
    val appName: String,
    val platform: String = "ANDROID",
)
