package com.lolaspeak.lolaspeak.modules.profile.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface ProfileActivityInput {
    fun displayLoaderState(visible: Boolean)
    fun displaySettings()
    fun displayLoginButtons(isAnonymousUser: Boolean)
    fun displayUserStreak(
        streaksCount: Int,
        freezeCount: Int,
        streaks: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    )
    fun displayActivityTime(time: Int)
    fun displayWordsSpoken(wordsCount: Int)
    fun displayCourse(courseId: Int)
    fun displayAchievement(item: AchievementItem, isNew: Boolean)
    fun displayScrollToStreak()
    fun displayShareStreak(currentStreakCount: Int)
    fun displayStreakDayCompleted(streakProgress: StreakProgress)
    fun displayUserStreakIconButtonShow(iconResId: Int)
    fun displayUserStreakIconButtonHide()
    fun displayIconChangeModal(lastAvailableIconNumber: Int)
    fun displayClose()
    fun displayLeaderboard()
    fun displayCompetitionStart()
    fun displayLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData)
    fun displayLeaderboardUserEdit(avatar: String, username: String)
    fun displayLoginButtonEnabled(enabled: Boolean)
    fun displayMainActivity(fromLogout: Boolean)
    fun displaySuccessEmailSent(email: String)
    fun displayHallOfFameCarousel(achievements: List<AchievementItem>)
    fun displayHallOfFame()
    fun displayYoutube()
    fun displayTiktok()
    fun displayFacebook()
    fun displayInstagram()
    fun displayYourSubscription(subscribed: Boolean)
    fun displayPaywall()
    fun displayWinbackOffer()
}
