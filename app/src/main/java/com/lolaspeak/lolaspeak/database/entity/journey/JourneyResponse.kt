package com.lolaspeak.lolaspeak.database.entity.journey


data class JourneyResponse(
    val journeySections: List<JourneySection>,
    val inboxStatus: String,
    val hasRecentActivity: Boolean,
    val streaksCount: Int,
    val streakActivated: Boolean,
    val congratulationNeeded: Boolean,
    val unitsPassedCount: Int
)
