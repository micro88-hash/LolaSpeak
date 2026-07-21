package com.lolaspeak.lolaspeak.database.entity.recent


data class RecentPeriod(
    val type: String,
    val data: List<RecentItem>
)
