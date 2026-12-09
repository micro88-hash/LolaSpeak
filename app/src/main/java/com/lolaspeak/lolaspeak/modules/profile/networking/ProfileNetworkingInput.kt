package com.lolaspeak.lolaspeak.modules.profile.networking

import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData

interface ProfileNetworkingInput {
    suspend fun getProgressData(): ProgressData?
    suspend fun increaseActivityTime(data: ActivityTimeResponseData)
    suspend fun getAchievementsProgress(): AchievementsProgressData?
}
