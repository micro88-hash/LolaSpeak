package com.lolaspeak.lolaspeak.modules.profile.presenter

import androidx.annotation.DrawableRes
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface ProfilePresenterInput {
    fun presentLoaderState(visible: Boolean)
    fun presentSettings()
    fun presentLoginButtons(isAnonymousUser: Boolean)
    fun presentUserStreak(
        streaksCount: Int,
        freezeCount: Int,
        streaks: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    )
    fun presentActivityTime(time: Int)
    fun presentWordsSpoken(wordsCount: Int)
    fun presentAchievement(item: AchievementItem, isNew: Boolean)
    fun presentScrollToStreak()
    fun presentShareStreak(currentStreakCount: Int)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentUserStreakIconButtonShow(@DrawableRes iconResId: Int)
    fun presentUserStreakIconButtonHide()
    fun presentIconChangeModal(lastAvailableIconNumber: Int)
    fun presentClose()
    fun presentLeaderboard()
    fun presentCompetitionStart()
    fun presentLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData)
    fun presentLeaderboardUserEdit(avatar: String, username: String)
    fun presentLoginButtonEnabled(enabled: Boolean)
    fun presentMainActivity(fromLogout: Boolean)
    fun presentSuccessEmailSent(email: String)
    fun presentHallOfFameCarousel(achievements: List<AchievementItem>)
    fun presentHallOfFame()
    fun presentYoutube()
    fun presentTiktok()
    fun presentFacebook()
    fun presentInstagram()
    fun presentYourSubscription(subscribed: Boolean)
    fun presentPaywall()
    fun presentWinbackOffer()
}
