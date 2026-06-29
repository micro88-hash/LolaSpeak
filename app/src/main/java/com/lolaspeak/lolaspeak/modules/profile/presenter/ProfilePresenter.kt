package com.lolaspeak.lolaspeak.modules.profile.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import io.sentry.protocol.User
import java.lang.ref.WeakReference
import java.util.List
class ProfilePresenter : ProfilePresenterInput {
    private var k: ,
    fun ProfilePresenter(activity: WeakReference<ProfileActivityInput>): public {
        activity = activity
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayLoaderState(visible)
    }
    fun presentSettings(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displaySettings()
    }
    fun presentLoginButtons(isAnonymousUser: Boolean): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayLoginButtons(isAnonymousUser)
    }
    fun presentUserStreak(streaksCount: Int, freezeCount: Int, streaks: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayUserStreak(streaksCount, freezeCount, streaks, challengeStreaksDays, challengeStreaksProgress)
    }
    fun presentActivityTime(time: Int): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayActivityTime(time)
    }
    fun presentWordsSpoken(wordsCount: Int): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayWordsSpoken(wordsCount)
    }
    fun presentAchievement(item: AchievementItem, isNew: Boolean): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayAchievement(item, isNew)
    }
    fun presentScrollToStreak(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayScrollToStreak()
    }
    fun presentShareStreak(currentStreakCount: Int): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayShareStreak(currentStreakCount)
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayStreakDayCompleted(streakProgress)
    }
    fun presentUserStreakIconButtonShow(iconResId: Int): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayUserStreakIconButtonShow(iconResId)
    }
    fun presentUserStreakIconButtonHide(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayUserStreakIconButtonHide()
    }
    fun presentIconChangeModal(lastAvailableIconNumber: Int): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayIconChangeModal(lastAvailableIconNumber)
    }
    fun presentClose(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayClose()
    }
    fun presentLeaderboard(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayLeaderboard()
    }
    fun presentCompetitionStart(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayCompetitionStart()
    }
    fun presentLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayLeaderboardButtons(leaderboardButtonsData)
    }
    fun presentLeaderboardUserEdit(avatar: String, username: String): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayLeaderboardUserEdit(avatar, username)
    }
    fun presentLoginButtonEnabled(enabled: Boolean): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayLoginButtonEnabled(enabled)
    }
    fun presentMainActivity(fromLogout: Boolean): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayMainActivity(fromLogout)
    }
    fun presentSuccessEmailSent(email: String): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displaySuccessEmailSent(email)
    }
    fun presentHallOfFameCarousel(achievements: List<AchievementItem>): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayHallOfFameCarousel(achievements)
    }
    fun presentHallOfFame(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayHallOfFame()
    }
    fun presentYoutube(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayYoutube()
    }
    fun presentTiktok(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayTiktok()
    }
    fun presentFacebook(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayFacebook()
    }
    fun presentInstagram(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayInstagram()
    }
    fun presentYourSubscription(subscribed: Boolean): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayYourSubscription(subscribed)
    }
    fun presentPaywall(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val profileActivityInput: ProfileActivityInput = activity.get()
        if (profileActivityInput != null) {
        profileActivityInput.displayWinbackOffer()
    }
}
