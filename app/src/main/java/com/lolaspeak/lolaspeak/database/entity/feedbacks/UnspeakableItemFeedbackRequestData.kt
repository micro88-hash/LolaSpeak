package com.lolaspeak.lolaspeak.database.entity.feedbacks


data class UnspeakableItemFeedbackRequestData(
    val pack: Int?,
    val words: List<Int>?,
    val rate: Int?,
    val appVersion: String,
    val appName: String,
    val platform: String = "ANDROID",
)
