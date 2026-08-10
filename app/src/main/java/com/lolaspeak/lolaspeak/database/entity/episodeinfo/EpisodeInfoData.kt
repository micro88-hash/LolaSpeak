package com.lolaspeak.lolaspeak.database.entity.episodeinfo


data class EpisodeInfoData(
    val id: Int,
    val name: String,
    val courseId: Int,
    val courseTitle: String,
    val tipsCount: Int,
    val progress: EpisodeInfoProgress?
)
