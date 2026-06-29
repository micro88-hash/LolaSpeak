package com.lolaspeak.lolaspeak.modules.profile.networking

import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface ProfileNetworkingInput {

    suspend fun getAchievementsProgress(): Any
    suspend fun getProgressData(): Any
    suspend fun increaseActivityTime(activityTimeResponseData: ActivityTimeResponseData): Any
}
