package com.lolaspeak.lolaspeak.database.entity.feedbacks

data class NewJourneyItemFeedbackRequestData(
    val unit: Int,
    val item: Int,
    val text: String?,
    val rate: Int?,
    val currentGlobalPosition: Int,
    val episodeTips: Boolean,
    val skipped: Boolean,
    val appVersion: String,
    val appName: String,
    val platform: String = "ANDROID",
)
