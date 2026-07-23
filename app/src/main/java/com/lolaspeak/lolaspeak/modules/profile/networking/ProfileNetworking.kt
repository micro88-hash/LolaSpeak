package com.lolaspeak.lolaspeak.modules.profile.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData

class ProfileNetworking(
    private val apiService: NetworkApiService
) : ProfileNetworkingInput {

    override suspend fun getProgressData(): ProgressData? {
        return try {
            apiService.getProgressData()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun increaseActivityTime(data: ActivityTimeResponseData) {
        try {
            apiService.increaseActivityTime(data)
        } catch (e: Exception) {
        }
    }

    override suspend fun getAchievementsProgress(): AchievementsProgressData? {
        return try {
            apiService.getAchievementsProgress()
        } catch (e: Exception) {
            null
        }
    }
}
