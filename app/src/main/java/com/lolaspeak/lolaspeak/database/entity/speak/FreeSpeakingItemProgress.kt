package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingItemProgress(
    val goalsPassed: Int,
    val quality: Float,
    val completed: Boolean,
    val averageLevel: String?,
    val nativeness: Float?
)
