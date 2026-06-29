package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class JourneyResponse(
    @SerializedName("congratulation_needed")
    val congratulationNeeded: Boolean,
    @SerializedName("has_recent_activity")
    val hasRecentActivity: Boolean,
    @SerializedName("inbox_status")
    val inboxStatus: String,
    @SerializedName("journey_sections")
    val journeySections: List<JourneySection>,
    @SerializedName("today_streak_activated")
    val streakActivated: Boolean,
    @SerializedName("streaks_count")
    val streaksCount: Int,
    @SerializedName("units_passed_count")
    val unitsPassedCount: Int
)
