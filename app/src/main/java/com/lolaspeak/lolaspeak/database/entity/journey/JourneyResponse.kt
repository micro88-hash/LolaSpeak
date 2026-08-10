package com.lolaspeak.lolaspeak.database.entity.journey


data class JourneyResponse(
    val congratulationNeeded: Boolean,
    val hasRecentActivity: Boolean,
    val inboxStatus: String,
    val journeySections: List<JourneySection>,
    val streakActivated: Boolean,
    val streaksCount: Int,
    val unitsPassedCount: Int
)
