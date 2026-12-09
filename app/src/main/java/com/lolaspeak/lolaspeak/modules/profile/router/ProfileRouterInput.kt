package com.lolaspeak.lolaspeak.modules.profile.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface ProfileRouterInput {
    fun close()
    fun openSettings()
    fun openCourse(id: Int)
    fun openAchievement(item: AchievementItem, isNew: Boolean)
    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openShareStreak(streakCount: Int)
    fun openIconChangeModal(lastAvailableIconNumber: Int)
    fun openLeaderboard()
    fun openCompetitionStart()
    fun openLeaderboardUserEdit(avatar: String, username: String)
    fun openMainActivity(fromLogout: Boolean)
    fun openHallOfFame()
    fun openYoutube()
    fun openTiktok()
    fun openFacebook()
    fun openInstagram()
    fun openPaywall()
    fun openWinbackOffer()
}
