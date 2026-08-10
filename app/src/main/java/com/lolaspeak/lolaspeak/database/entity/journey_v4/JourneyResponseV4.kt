package com.lolaspeak.lolaspeak.database.entity.journey_v4


data class JourneyResponseV4(
    val journeySections: JourneySectionsData,
    val inboxStatus: String,
    val hasRecentActivity: Boolean,
    val streaksCount: Int,
    val streakActivated: Boolean,
    val congratulationNeeded: Boolean,
    val unitsPassedCount: Int
)
