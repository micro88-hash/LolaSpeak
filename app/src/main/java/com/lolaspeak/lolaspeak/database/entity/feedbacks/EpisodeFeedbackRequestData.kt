package com.lolaspeak.lolaspeak.database.entity.feedbacks


data class EpisodeFeedbackRequestData(
    val episodeId: Int,
    val text: String?,
    val rate: Int?
)
