package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class OnboardingFinishedProperties(
    val age: String,
    @SerializedName("engagement_rate")
    val engagementRate: Float,
    val how: Integer,
    val language: String,
    @SerializedName("notification_enabled")
    val notificationEnabled: Boolean,
    @SerializedName("preferred_practice_time_minutes")
    val preferredPracticeTimeMinutes: Int,
    @SerializedName("total_time_seconds")
    val totalTimeSeconds: Float,
    @SerializedName("user_level")
    val userLevel: String
)
