package com.lolaspeak.lolaspeak.database.entity.feedbacks


data class JourneyItemFeedbackRequestData(
    val unitId: Int,
    val type: String,
    val rate: Int,
    val appVersion: String,
    val appName: String,
    val platform: String = "ANDROID",
)
