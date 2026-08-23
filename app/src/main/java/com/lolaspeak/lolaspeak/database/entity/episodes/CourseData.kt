package com.lolaspeak.lolaspeak.database.entity.episodes

data class CourseData(
    val courseData: CourseDataInfo,
    val benefits: List<Benefits>,
    val episodes: List<EpisodePreview>,
)
