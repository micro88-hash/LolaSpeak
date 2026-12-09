package com.lolaspeak.lolaspeak.modules.journey.presenter

import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class JourneyPresenter(
    private val fragment: WeakReference<JourneyFragmentInput>
) : JourneyPresenterInput {

    override fun presentPaywall(source: Source) {
        fragment.get()?.displayPaywall(source)
    }

    override fun presentJourneyItems(items: List<JourneyItem>) {
        fragment.get()?.displayJourneyItems(items)
    }

    override fun presentNextSections(items: List<JourneyNextSectionItem>) {
        fragment.get()?.displayNextSections(items)
    }

    override fun presentCurrentPosition() {
        fragment.get()?.displayCurrentPosition()
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        fragment.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun notifyFirstLoadStarted() {
        fragment.get()?.notifyFirstLoadStarted()
    }

    override fun notifyFirstLoadCompleted() {
        fragment.get()?.notifyFirstLoadCompleted()
    }

    override fun presentProfile(scrollToStreak: Boolean) {
        fragment.get()?.displayProfile(scrollToStreak)
    }

    override fun presentWordsToLearn(journeyItemId: Int) {
        fragment.get()?.displayWordsToLearn(journeyItemId)
    }

    override fun presentWordsPractice(journeyItemId: Int, journeyWordsType: String) {
        fragment.get()?.displayWordsPractice(journeyItemId, journeyWordsType)
    }

    override fun presentDailyWordsWidgetModal() {
        fragment.get()?.displayDailyWordsWidgetModal()
    }

    override fun presentCurrentSectionName(currentSectionName: String) {
        fragment.get()?.displayCurrentSectionName(currentSectionName)
    }

    override fun presentSectionsList() {
        fragment.get()?.displaySectionsList()
    }

    override fun presentJourneySettingsActivity() {
        fragment.get()?.displayJourneySettingsActivity()
    }

    override fun presentLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Int?) {
        fragment.get()?.displayLeaderboardButton(data, xpDelta)
    }

    override fun presentLeaderboard() {
        fragment.get()?.displayLeaderboard()
    }

    override fun presentCompetitionStart() {
        fragment.get()?.displayCompetitionStart()
    }

    override fun presentLeaderboardResult(data: LeaderboardResultData) {
        fragment.get()?.displayLeaderboardResult(data)
    }

    override fun presentGiftPurchaseScreen() {
        fragment.get()?.displayGiftPurchaseScreen()
    }

    override fun presentPronunciation(packId: Int, unitId: Int?) {
        fragment.get()?.displayPronunciation(packId, unitId)
    }

    override fun presentEpisode(
        episodeId: Int,
        unitId: Int?,
        nonPauseMode: Boolean,
        useReadAndSpeakMode: Boolean,
        improveEpisodesPronunciation: Boolean
    ) {
        fragment.get()?.displayEpisode(
            episodeId,
            unitId,
            nonPauseMode,
            useReadAndSpeakMode,
            improveEpisodesPronunciation
        )
    }

    override fun presentEpisodeTips(episodeId: Int, unitId: Int?) {
        fragment.get()?.displayEpisodeTips(episodeId, unitId)
    }

    override fun presentWatchVideo(videoId: Int, unitId: Int?) {
        fragment.get()?.displayWatchVideo(videoId, unitId)
    }

    override fun presentChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean) {
        fragment.get()?.displayChatPractice(chatId, chatDifficulty, isFreeSpeaking)
    }

    override fun presentLoaderState(visible: Boolean) {
        fragment.get()?.displayLoaderState(visible)
    }

    override fun preloadPreviewImages(imageUrls: List<String>) {
        fragment.get()?.preloadPreviewImages(imageUrls)
    }

    override fun hideParentLoader() {
        fragment.get()?.hideParentLoader()
    }

    override fun presentFiveStarRateModal(
        journeyItemTypeSettingsMode: FiveStarRateModal.JourneyItemTypeSettingsMode,
        journeyItemType: JourneyItemType?
    ) {
        fragment.get()?.displayFiveStarRateModal(journeyItemTypeSettingsMode, journeyItemType)
    }

    override fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int) {
        fragment.get()?.displayFeedbackModal(dialogKind, episodeId, courseId)
    }

    override fun presentNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback) {
        fragment.get()?.displayNewJourneyItemTextFeedback(feedbackData)
    }

    override fun presentJourneyFlowNotification(type: JourneyItemType) {
        fragment.get()?.displayJourneyFlowNotification(type)
    }

    override fun presentStreakButton(currentStreak: Int, streakActivated: Boolean) {
        fragment.get()?.displayStreakButton(currentStreak, streakActivated)
    }

    override fun presentHeader(isNewFlow: Boolean) {
        fragment.get()?.displayHeader(isNewFlow)
    }

    override fun presentSectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean) {
        fragment.get()?.displaySectionDataOld(sectionNumber, sectionName, withHapticFeedback)
    }

    override fun presentSmoothScrollToPosition(index: Int, isUnitItem: Boolean) {
        fragment.get()?.displaySmoothScrollToPosition(index, isUnitItem)
    }

    override fun presentInstantScrollToPosition(index: Int, isUnitItem: Boolean) {
        fragment.get()?.displayInstantScrollToPosition(index, isUnitItem)
    }

    override fun presentUnitCompleted(
        unitNumber: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    ) {
        fragment.get()?.displayUnitCompleted(
            unitNumber,
            showSectionCompleted,
            sectionNumber,
            sectionName,
            sectionImage,
            sectionLessons
        )
    }

    override fun presentAchievement(achievement: AchievementItem) {
        fragment.get()?.displayAchievement(achievement)
    }

    override fun presentFutureJourneyContentHint() {
        fragment.get()?.displayFutureJourneyContentHint()
    }

    override fun presentLockedJourneyContentHint() {
        fragment.get()?.displayLockedJourneyContentHint()
    }
}
