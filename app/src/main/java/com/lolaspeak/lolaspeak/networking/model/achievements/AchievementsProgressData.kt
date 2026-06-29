package com.lolaspeak.lolaspeak.networking.model.achievements

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.util.List
data class AchievementsProgressData(
    val completed: List<AchievementsProgressDataItem>,
    @SerializedName("current_streak")
    val currentStreak: StreakProgress,
    @SerializedName("in_progress")
    val inProgress: List<AchievementsProgressDataItem>
)
