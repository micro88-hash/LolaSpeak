package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class OnboardingFinishedProperties(
    @SerializedName("total_time_seconds")
    val totalTimeSeconds: Float,
    @SerializedName("engagement_rate")
    val engagementRate: Float,
    val age: String?,
    val how: Int?,
    @SerializedName("user_level")
    val userLevel: String,
    @SerializedName("preferred_practice_time_minutes")
    val preferredPracticeTimeMinutes: Int,
    @SerializedName("notification_enabled")
    val notificationEnabled: Boolean,
    val language: String
)
