package com.lolaspeak.lolaspeak.modules.feedback.model

data class FeedbackModel(
    val type: String,
    val uuid: String,
    val date: Long,
    val episodeId: Int?,
    val courseId: Int?,
    val text: String = "",
    val courseText: String = "",
    val emoji: String = "",
    val courseEmoji: String = ""
)
