package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journey_response_info")
data class JourneyResponseInfo(
    @PrimaryKey
    val id: Int,
    val inboxStatus: String,
    val hasRecentActivity: Boolean,
    val streaksCount: Int,
    val streakActivated: Boolean,
    val congratulationNeeded: Boolean,
    val unitsPassedCount: Int
)