package com.lolaspeak.lolaspeak.modules.profile.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import io.sentry.protocol.User
import java.util.List
interface ProfilePresenterInput {

    fun presentAchievement(item: AchievementItem, isNew: Boolean): Unit
    fun presentActivityTime(time: Int): Unit
    fun presentClose(): Unit
    fun presentCompetitionStart(): Unit
    fun presentFacebook(): Unit
    fun presentHallOfFame(): Unit
    fun presentHallOfFameCarousel(achievements: List<AchievementItem>): Unit
    fun presentIconChangeModal(lastAvailableIconNumber: Int): Unit
    fun presentInstagram(): Unit
    fun presentLeaderboard(): Unit
    fun presentLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData): Unit
    fun presentLeaderboardUserEdit(avatar: String, username: String): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLoginButtonEnabled(enabled: Boolean): Unit
    fun presentLoginButtons(isAnonymousUser: Boolean): Unit
    fun presentMainActivity(fromLogout: Boolean): Unit
    fun presentPaywall(): Unit
    fun presentScrollToStreak(): Unit
    fun presentSettings(): Unit
    fun presentShareStreak(currentStreakCount: Int): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentSuccessEmailSent(email: String): Unit
    fun presentTiktok(): Unit
    fun presentUserStreak(streaksCount: Int, freezeCount: Int, streaks: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit
    fun presentUserStreakIconButtonHide(): Unit
    fun presentUserStreakIconButtonShow(iconResId: Int): Unit
    fun presentWinbackOffer(): Unit
    fun presentWordsSpoken(wordsCount: Int): Unit
    fun presentYourSubscription(subscribed: Boolean): Unit
    fun presentYoutube(): Unit
}
