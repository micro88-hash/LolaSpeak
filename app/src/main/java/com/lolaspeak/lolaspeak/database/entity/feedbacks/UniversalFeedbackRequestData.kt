package com.lolaspeak.lolaspeak.database.entity.feedbacks


data class UniversalFeedbackRequestData(
    val reasons: List<String>,
    val text: String,
    val rate: Int,
    val itemId: Int,
    val containerId: Int?,
    val osVersion: String,
    val appVersion: String,
    val deviceModel: String,
    val kind: String,
    val platform: String = "ANDROID",
)
