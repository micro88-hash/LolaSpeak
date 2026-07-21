package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo
data class NewJourneyItemFeedbackRequestData(
    val unit: Int,
    val item: Int,
    val text: String?,
    val rate: Int?,
    @ColumnInfo("current_global_position")
    val currentGlobalPosition: Int,
    @ColumnInfo("episode_tips")
    val episodeTips: Boolean,
    val skipped: Boolean,
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("app_name")
    val appName: String,
    val platform: String = "ANDROID",
)
