package com.lolaspeak.lolaspeak.database.entity.watchpacks


data class WatchVideoPreview(
    val id: Int,
    val name: String,
    val coverImage: String?,
    val duration: Float,
    val status: String,
    val available: Boolean
)
