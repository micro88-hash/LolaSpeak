package com.lolaspeak.lolaspeak.database.entity.episodes


data class EpisodePreview(
    val id: Int,
    val name: String,
    val duration: Float,
    val cover: String?,
    val progress: EpisodePreviewProgress?,
    val tipsCount: Int,
    val available: Boolean
)
