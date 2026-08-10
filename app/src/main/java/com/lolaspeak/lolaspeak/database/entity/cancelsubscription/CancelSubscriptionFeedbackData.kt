package com.lolaspeak.lolaspeak.database.entity.cancelsubscription


data class CancelSubscriptionFeedbackData(
    val appVersion: String,
    val deviceModel: String,
    val osVersion: String,
    val platform: String = "ANDROID",
    val reasons: List<String>,
    val source: String,
    val text: String
)
