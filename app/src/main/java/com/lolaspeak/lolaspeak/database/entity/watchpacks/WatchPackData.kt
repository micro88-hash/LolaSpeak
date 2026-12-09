package com.lolaspeak.lolaspeak.database.entity.watchpacks


data class WatchPackData(
    val id: Int,
    val title: String,
    val coverShape: String,
    val isWholeCollection: Boolean,
    val items: List<WatchVideoPreview>,
    val completedCount: Int,
    val totalCount: Int,
    val meta: String?
)
