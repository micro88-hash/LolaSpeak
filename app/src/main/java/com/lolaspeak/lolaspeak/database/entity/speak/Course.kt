package com.lolaspeak.lolaspeak.database.entity.speak


data class Course(
    val available: Boolean,
    val availableForFree: Boolean,
    val completed: Boolean,
    val completedEpisodesCount: Int,
    val coverImage: String?,
    val episodesCount: Int,
    val hasLoscar: Boolean,
    val id: Int,
    val titleImage: String?
)
