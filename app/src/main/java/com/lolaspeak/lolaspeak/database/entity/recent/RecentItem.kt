package com.lolaspeak.lolaspeak.database.entity.recent


data class RecentItem(
    val kindOfRecent: String,
    val cover: String,
    val title: String,
    val secondaryTitle: String,
    val itemId: Int,
    val dateTime: String,
    val available: Boolean
)
