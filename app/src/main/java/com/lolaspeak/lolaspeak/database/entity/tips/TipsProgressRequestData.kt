package com.lolaspeak.lolaspeak.database.entity.tips


data class TipsProgressRequestData(
    val tipId: Int,
    val completed: Boolean,
    val journeyUnitId: Int?
)
