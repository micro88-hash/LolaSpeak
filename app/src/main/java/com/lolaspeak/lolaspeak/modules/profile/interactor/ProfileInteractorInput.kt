package com.lolaspeak.lolaspeak.modules.profile.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
interface ProfileInteractorInput {

    fun initialize(): Unit
    fun onResume(): Unit
    fun openSettings(): Unit
    fun requestAchievement(item: AchievementItem): Unit
    fun requestAuthorization(email: String, packageName: String): Unit
    fun requestChangeIcon(): Unit
    fun requestClose(): Unit
    fun requestCompetitionStart(): Unit
    fun requestCurrentIconUpdate(): Unit
    fun requestFacebook(): Unit
    fun requestHallOfFame(): Unit
    fun requestInstagram(): Unit
    fun requestLeaderboard(): Unit
    fun requestLeaderboardUserEdit(): Unit
    fun requestPaywall(): Unit
    fun requestShareStreak(): Unit
    fun requestTiktok(): Unit
    fun requestYoutube(): Unit
}
