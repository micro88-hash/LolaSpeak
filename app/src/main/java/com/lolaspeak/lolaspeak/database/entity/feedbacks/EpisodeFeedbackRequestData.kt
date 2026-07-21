package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo

data class EpisodeFeedbackRequestData(
    @ColumnInfo("episode")
    val episodeId: Int,
    val text: String?,
    val rate: Int?
)
