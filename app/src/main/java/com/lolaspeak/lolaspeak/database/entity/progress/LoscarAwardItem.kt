package com.lolaspeak.lolaspeak.database.entity.progress


data class LoscarAwardItem(
    val completedEpisodesCount: Int,
    val courseId: Int,
    val episodesCount: Int,
    val titleImage: String?
)
