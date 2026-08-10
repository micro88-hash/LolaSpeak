package com.lolaspeak.lolaspeak.database.entity.watchpacks


data class WatchVideoPreview(
    val available: Boolean,
    val coverImage: String?,
    val duration: Float,
    val id: Int,
    val name: String,
    val status: String
)
