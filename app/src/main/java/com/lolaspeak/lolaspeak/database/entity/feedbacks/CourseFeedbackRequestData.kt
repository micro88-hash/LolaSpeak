package com.lolaspeak.lolaspeak.database.entity.feedbacks

import androidx.room.ColumnInfo

data class CourseFeedbackRequestData(
    @ColumnInfo("course")
    val courseId: Int,
    val text: String?,
    val rate: Int?
)
