package com.lolaspeak.lolaspeak.modules.profile.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface ProfileInteractorInput {
    fun initialize()
    fun onResume()
    fun openSettings()
    fun requestShareStreak()
    fun requestChangeIcon()
    fun requestCurrentIconUpdate()
    fun requestClose()
    fun requestLeaderboard()
    fun requestCompetitionStart()
    fun requestLeaderboardUserEdit()
    fun requestAuthorization(email: String, packageName: String)
    fun requestHallOfFame()
    fun requestAchievement(item: AchievementItem)
    fun requestYoutube()
    fun requestTiktok()
    fun requestFacebook()
    fun requestInstagram()
    fun requestPaywall()
}
