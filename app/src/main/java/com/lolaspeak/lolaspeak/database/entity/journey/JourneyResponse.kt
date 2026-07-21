package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.ColumnInfo

data class JourneyResponse(
    @ColumnInfo("congratulation_needed")
    val congratulationNeeded: Boolean,
    @ColumnInfo("has_recent_activity")
    val hasRecentActivity: Boolean,
    @ColumnInfo("inbox_status")
    val inboxStatus: String,
    @ColumnInfo("journey_sections")
    val journeySections: List<JourneySection>,
    @ColumnInfo("today_streak_activated")
    val streakActivated: Boolean,
    @ColumnInfo("streaks_count")
    val streaksCount: Int,
    @ColumnInfo("units_passed_count")
    val unitsPassedCount: Int
)
