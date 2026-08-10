package com.lolaspeak.lolaspeak.database.entity.watchvideo


data class WatchVideoProgressRequestData(
    val videoId: Int,
    val completed: Boolean,
    val source: String,
    val journeyUnitId: Int?
)
