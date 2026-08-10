package com.lolaspeak.lolaspeak.database.entity.journey_v4


data class JourneyResponseV4(
    val congratulationNeeded: Boolean,
    val hasRecentActivity: Boolean,
    val inboxStatus: String,
    val journeySections: JourneySectionsData,
    val streakActivated: Boolean,
    val streaksCount: Int,
    val unitsPassedCount: Int
)
