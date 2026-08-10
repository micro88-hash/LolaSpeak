package com.lolaspeak.lolaspeak.database.entity.watchpacks


data class WatchPackData(
    val completedCount: Int,
    val coverShape: String,
    val id: Int,
    val isWholeCollection: Boolean,
    val items: List<WatchVideoPreview>,
    val meta: String?,
    val title: String,
    val totalCount: Int
)
