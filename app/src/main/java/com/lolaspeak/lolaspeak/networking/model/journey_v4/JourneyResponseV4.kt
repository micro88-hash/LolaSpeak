package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class JourneyResponseV4(
    @SerializedName("congratulation_needed")
    val congratulationNeeded: Boolean,
    @SerializedName("has_recent_activity")
    val hasRecentActivity: Boolean,
    @SerializedName("inbox_status")
    val inboxStatus: String,
    @SerializedName("journey_sections")
    val journeySections: JourneySectionsData,
    @SerializedName("today_streak_activated")
    val streakActivated: Boolean,
    @SerializedName("streaks_count")
    val streaksCount: Int,
    @SerializedName("units_passed_count")
    val unitsPassedCount: Int
)
