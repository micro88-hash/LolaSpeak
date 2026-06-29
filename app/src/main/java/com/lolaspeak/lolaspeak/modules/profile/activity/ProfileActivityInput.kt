package com.lolaspeak.lolaspeak.modules.profile.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import io.sentry.protocol.User
import java.util.List
interface ProfileActivityInput {

    fun displayAchievement(item: AchievementItem, isNew: Boolean): Unit
    fun displayActivityTime(time: Int): Unit
    fun displayClose(): Unit
    fun displayCompetitionStart(): Unit
    fun displayCourse(courseId: Int): Unit
    fun displayFacebook(): Unit
    fun displayHallOfFame(): Unit
    fun displayHallOfFameCarousel(achievements: List<AchievementItem>): Unit
    fun displayIconChangeModal(lastAvailableIconNumber: Int): Unit
    fun displayInstagram(): Unit
    fun displayLeaderboard(): Unit
    fun displayLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData): Unit
    fun displayLeaderboardUserEdit(avatar: String, username: String): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLoginButtonEnabled(enabled: Boolean): Unit
    fun displayLoginButtons(isAnonymousUser: Boolean): Unit
    fun displayMainActivity(fromLogout: Boolean): Unit
    fun displayPaywall(): Unit
    fun displayScrollToStreak(): Unit
    fun displaySettings(): Unit
    fun displayShareStreak(currentStreakCount: Int): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displaySuccessEmailSent(email: String): Unit
    fun displayTiktok(): Unit
    fun displayUserStreak(streaksCount: Int, freezeCount: Int, streaks: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit
    fun displayUserStreakIconButtonHide(): Unit
    fun displayUserStreakIconButtonShow(iconResId: Int): Unit
    fun displayWinbackOffer(): Unit
    fun displayWordsSpoken(wordsCount: Int): Unit
    fun displayYourSubscription(subscribed: Boolean): Unit
    fun displayYoutube(): Unit
}
