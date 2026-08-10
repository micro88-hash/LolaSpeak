package com.lolaspeak.lolaspeak.database.entity.recent


data class RecentItem(
    val available: Boolean,
    val cover: String,
    val dateTime: String,
    val itemId: Int,
    val kindOfRecent: String,
    val secondaryTitle: String,
    val title: String
)
