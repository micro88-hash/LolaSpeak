package com.lolaspeak.lolaspeak.database.entity.episodes


data class EpisodePreview(
    val available: Boolean,
    val cover: String?,
    val duration: Float,
    val id: Int,
    val name: String,
    val progress: EpisodePreviewProgress?,
    val tipsCount: Int
)
