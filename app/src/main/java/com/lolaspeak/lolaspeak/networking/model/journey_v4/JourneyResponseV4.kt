package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.google.gson.annotations.SerializedName

data class JourneyResponseV4(
    @SerializedName("journey_sections")
    val journeySections: JourneySectionsData,
    @SerializedName("inbox_status")
    val inboxStatus: String,
    @SerializedName("has_recent_activity")
    val hasRecentActivity: Boolean,
    @SerializedName("streaks_count")
    val streaksCount: Int,
    @SerializedName("today_streak_activated")
    val streakActivated: Boolean,
    @SerializedName("congratulation_needed")
    val congratulationNeeded: Boolean,
    @SerializedName("units_passed_count")
    val unitsPassedCount: Int
)
