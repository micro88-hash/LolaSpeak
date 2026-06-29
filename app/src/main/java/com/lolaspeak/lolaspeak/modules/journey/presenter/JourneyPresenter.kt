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
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
class JourneyPresenter : JourneyPresenterInput {
    private var k: ,
    fun JourneyPresenter(fragment: WeakReference<JourneyFragmentInput>): public {
        fragment = fragment
    }
    fun presentPaywall(source: Source): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayPaywall(source)
    }
    fun presentJourneyItems(items: List<JourneyItem>): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayJourneyItems(items)
    }
    fun presentNextSections(items: List<JourneyNextSectionItem>): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayNextSections(items)
    }
    fun presentCurrentPosition(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayCurrentPosition()
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayStreakDayCompleted(streakProgress)
    }
    fun notifyFirstLoadStarted(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.notifyFirstLoadStarted()
    }
    fun notifyFirstLoadCompleted(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.notifyFirstLoadCompleted()
    }
    fun presentProfile(scrollToStreak: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayProfile(scrollToStreak)
    }
    fun presentWordsToLearn(journeyItemId: Int): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayWordsToLearn(journeyItemId)
    }
    fun presentWordsPractice(journeyItemId: Int, journeyWordsType: String): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayWordsPractice(journeyItemId, journeyWordsType)
    }
    fun presentDailyWordsWidgetModal(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayDailyWordsWidgetModal()
    }
    fun presentCurrentSectionName(currentSectionName: String): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayCurrentSectionName(currentSectionName)
    }
    fun presentSectionsList(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displaySectionsList()
    }
    fun presentJourneySettingsActivity(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayJourneySettingsActivity()
    }
    fun presentLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Integer): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayLeaderboardButton(data, xpDelta)
    }
    fun presentLeaderboard(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayLeaderboard()
    }
    fun presentCompetitionStart(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayCompetitionStart()
    }
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayLeaderboardResult(data)
    }
    fun presentGiftPurchaseScreen(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayGiftPurchaseScreen()
    }
    fun presentPronunciation(packId: Int, unitId: Integer): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayPronunciation(packId, unitId)
    }
    fun presentEpisode(episodeId: Int, unitId: Integer, nonPauseMode: Boolean, useReadAndSpeakMode: Boolean, improveEpisodesPronunciation: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayEpisode(episodeId, unitId, nonPauseMode, useReadAndSpeakMode, improveEpisodesPronunciation)
    }
    fun presentEpisodeTips(episodeId: Int, unitId: Integer): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayEpisodeTips(episodeId, unitId)
    }
    fun presentWatchVideo(videoId: Int, unitId: Integer): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayWatchVideo(videoId, unitId)
    }
    fun presentChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayChatPractice(chatId, chatDifficulty, isFreeSpeaking)
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayLoaderState(visible)
    }
    fun preloadPreviewImages(imageUrls: List<String>): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.preloadPreviewImages(imageUrls)
    }
    fun hideParentLoader(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.hideParentLoader()
    }
    fun presentFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayFiveStarRateModal(journeyItemTypeSettingsMode, journeyItemType)
    }
    fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayFeedbackModal(dialogKind, episodeId, courseId)
    }
    fun presentNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayNewJourneyItemTextFeedback(feedbackData)
    }
    fun presentJourneyFlowNotification(type: JourneyItemType): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayJourneyFlowNotification(type)
    }
    fun presentStreakButton(currentStreak: Int, streakActivated: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayStreakButton(currentStreak, streakActivated)
    }
    fun presentHeader(isNewFlow: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayHeader(isNewFlow)
    }
    fun presentSectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displaySectionDataOld(sectionNumber, sectionName, withHapticFeedback)
    }
    fun presentSmoothScrollToPosition(index: Int, isUnitItem: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displaySmoothScrollToPosition(index, isUnitItem)
    }
    fun presentInstantScrollToPosition(index: Int, isUnitItem: Boolean): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayInstantScrollToPosition(index, isUnitItem)
    }
    fun presentUnitCompleted(unitNumber: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayUnitCompleted(unitNumber, showSectionCompleted, sectionNumber, sectionName, sectionImage, sectionLessons)
    }
    fun presentAchievement(achievement: AchievementItem): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayAchievement(achievement)
    }
    fun presentFutureJourneyContentHint(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayFutureJourneyContentHint()
    }
    fun presentLockedJourneyContentHint(): Unit {
        val journeyFragmentInput: JourneyFragmentInput = fragment.get()
        if (journeyFragmentInput != null) {
        journeyFragmentInput.displayLockedJourneyContentHint()
    }
}
