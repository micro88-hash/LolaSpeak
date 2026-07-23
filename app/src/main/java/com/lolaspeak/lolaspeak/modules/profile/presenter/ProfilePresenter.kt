package com.lolaspeak.lolaspeak.modules.profile.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference

class ProfilePresenter(
    private val activity: WeakReference<ProfileActivityInput>
) : ProfilePresenterInput {

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentSettings() {
        activity.get()?.displaySettings()
    }

    override fun presentLoginButtons(isAnonymousUser: Boolean) {
        activity.get()?.displayLoginButtons(isAnonymousUser)
    }

    override fun presentUserStreak(
        streaksCount: Int,
        freezeCount: Int,
        streaks: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    ) {
        activity.get()?.displayUserStreak(
            streaksCount,
            freezeCount,
            streaks,
            challengeStreaksDays,
            challengeStreaksProgress
        )
    }

    override fun presentActivityTime(time: Int) {
        activity.get()?.displayActivityTime(time)
    }

    override fun presentWordsSpoken(wordsCount: Int) {
        activity.get()?.displayWordsSpoken(wordsCount)
    }

    override fun presentAchievement(item: AchievementItem, isNew: Boolean) {
        activity.get()?.displayAchievement(item, isNew)
    }

    override fun presentScrollToStreak() {
        activity.get()?.displayScrollToStreak()
    }

    override fun presentShareStreak(currentStreakCount: Int) {
        activity.get()?.displayShareStreak(currentStreakCount)
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        activity.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun presentUserStreakIconButtonShow(iconResId: Int) {
        activity.get()?.displayUserStreakIconButtonShow(iconResId)
    }

    override fun presentUserStreakIconButtonHide() {
        activity.get()?.displayUserStreakIconButtonHide()
    }

    override fun presentIconChangeModal(lastAvailableIconNumber: Int) {
        activity.get()?.displayIconChangeModal(lastAvailableIconNumber)
    }

    override fun presentClose() {
        activity.get()?.displayClose()
    }

    override fun presentLeaderboard() {
        activity.get()?.displayLeaderboard()
    }

    override fun presentCompetitionStart() {
        activity.get()?.displayCompetitionStart()
    }

    override fun presentLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData) {
        activity.get()?.displayLeaderboardButtons(leaderboardButtonsData)
    }

    override fun presentLeaderboardUserEdit(avatar: String, username: String) {
        activity.get()?.displayLeaderboardUserEdit(avatar, username)
    }

    override fun presentLoginButtonEnabled(enabled: Boolean) {
        activity.get()?.displayLoginButtonEnabled(enabled)
    }

    override fun presentMainActivity(fromLogout: Boolean) {
        activity.get()?.displayMainActivity(fromLogout)
    }

    override fun presentSuccessEmailSent(email: String) {
        activity.get()?.displaySuccessEmailSent(email)
    }

    override fun presentHallOfFameCarousel(achievements: List<AchievementItem>) {
        activity.get()?.displayHallOfFameCarousel(achievements)
    }

    override fun presentHallOfFame() {
        activity.get()?.displayHallOfFame()
    }

    override fun presentYoutube() {
        activity.get()?.displayYoutube()
    }

    override fun presentTiktok() {
        activity.get()?.displayTiktok()
    }

    override fun presentFacebook() {
        activity.get()?.displayFacebook()
    }

    override fun presentInstagram() {
        activity.get()?.displayInstagram()
    }

    override fun presentYourSubscription(subscribed: Boolean) {
        activity.get()?.displayYourSubscription(subscribed)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }
}
