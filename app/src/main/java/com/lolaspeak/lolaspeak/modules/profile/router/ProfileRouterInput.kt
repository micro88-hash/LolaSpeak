package com.lolaspeak.lolaspeak.modules.profile.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import io.sentry.protocol.User
interface ProfileRouterInput {

    fun close(): Unit
    fun openAchievement(item: AchievementItem, isNew: Boolean): Unit
    fun openCompetitionStart(): Unit
    fun openCourse(id: Int): Unit
    fun openFacebook(): Unit
    fun openHallOfFame(): Unit
    fun openIconChangeModal(lastAvailableIconNumber: Int): Unit
    fun openInstagram(): Unit
    fun openLeaderboard(): Unit
    fun openLeaderboardUserEdit(avatar: String, username: String): Unit
    fun openMainActivity(fromLogout: Boolean): Unit
    fun openPaywall(): Unit
    fun openSettings(): Unit
    fun openShareStreak(streakCount: Int): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openTiktok(): Unit
    fun openWinbackOffer(): Unit
    fun openYoutube(): Unit
}
