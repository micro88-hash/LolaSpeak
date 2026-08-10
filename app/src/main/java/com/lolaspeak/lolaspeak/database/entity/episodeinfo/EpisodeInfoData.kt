package com.lolaspeak.lolaspeak.database.entity.episodeinfo


data class EpisodeInfoData(
    val courseId: Int,
    val courseTitle: String,
    val id: Int,
    val name: String,
    val progress: EpisodeInfoProgress?,
    val tipsCount: Int
)
