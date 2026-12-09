package com.lolaspeak.lolaspeak.database.entity.feedbacks


data class CourseFeedbackRequestData(
    val courseId: Int,
    val text: String?,
    val rate: Int?
)
