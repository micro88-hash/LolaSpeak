package com.lolaspeak.lolaspeak.database.entity.cancelsubscription


data class CancelSubscriptionFeedbackData(
    val reasons: List<String>,
    val text: String,
    val osVersion: String,
    val appVersion: String,
    val deviceModel: String,
    val source: String,
    val platform: String = "ANDROID"
)
