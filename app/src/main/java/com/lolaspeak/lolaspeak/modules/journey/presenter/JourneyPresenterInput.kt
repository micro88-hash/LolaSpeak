package com.lolaspeak.lolaspeak.modules.journey.presenter

import com.lolaspeak.lolaspeak.components.FiveStarRateModal.JourneyItemTypeSettingsMode
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface JourneyPresenterInput {

    fun hideParentLoader()
    fun notifyFirstLoadCompleted()
    fun notifyFirstLoadStarted()
    fun preloadPreviewImages(imageUrls: List<String>)
    fun presentAchievement(achievement: AchievementItem)
    fun presentChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean)
    fun presentCompetitionStart()
    fun presentCurrentPosition()
    fun presentCurrentSectionName(currentSectionName: String)
    fun presentDailyWordsWidgetModal()
    fun presentEpisode(
        episodeId: Int,
        unitId: Int?,
        nonPauseMode: Boolean,
        useReadAndSpeakMode: Boolean,
        improveEpisodesPronunciation: Boolean
    )
    fun presentEpisodeTips(episodeId: Int, unitId: Int?)
    fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int)
    fun presentFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType?)
    fun presentFutureJourneyContentHint()
    fun presentGiftPurchaseScreen()
    fun presentHeader(isNewFlow: Boolean)
    fun presentInstantScrollToPosition(index: Int, isUnitItem: Boolean)
    fun presentJourneyFlowNotification(type: JourneyItemType)
    fun presentJourneyItems(items: List<JourneyItem>)
    fun presentJourneySettingsActivity()
    fun presentLeaderboard()
    fun presentLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Int?)
    fun presentLeaderboardResult(data: LeaderboardResultData)
    fun presentLoaderState(visible: Boolean)
    fun presentLockedJourneyContentHint()
    fun presentNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback)
    fun presentNextSections(items: List<JourneyNextSectionItem>)
    fun presentPaywall(source: Source)
    fun presentProfile(scrollToStreak: Boolean)
    fun presentPronunciation(packId: Int, unitId: Int?)
    fun presentSectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean)
    fun presentSectionsList()
    fun presentSmoothScrollToPosition(index: Int, isUnitItem: Boolean)
    fun presentStreakButton(currentStreak: Int, streakActivated: Boolean)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentUnitCompleted(
        unitNumber: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    )
    fun presentWatchVideo(videoId: Int, unitId: Int?)
    fun presentWordsPractice(journeyItemId: Int, journeyWordsType: String)
    fun presentWordsToLearn(journeyItemId: Int)
}
