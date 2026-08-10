package com.lolaspeak.lolaspeak.database.entity.speak


data class Course(
    val id: Int,
    val titleImage: String?,
    val coverImage: String?,
    val episodesCount: Int,
    val completedEpisodesCount: Int,
    val availableForFree: Boolean,
    val hasLoscar: Boolean,
    val available: Boolean,
    val completed: Boolean
)
