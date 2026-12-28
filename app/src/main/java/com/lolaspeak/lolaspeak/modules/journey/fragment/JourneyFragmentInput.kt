package com.lolaspeak.lolaspeak.modules.journey.fragment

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

interface JourneyFragmentInput {

    fun displayAchievement(achievement: AchievementItem)
    fun displayChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean)
    fun displayCompetitionStart()
    fun displayCurrentPosition()
    fun displayCurrentSectionName(currentSectionName: String)
    fun displayDailyWordsWidgetModal()
    fun displayEpisode(
        episodeId: Int,
        unitId: Int?,
        nonPauseMode: Boolean,
        useReadAndSpeakMode: Boolean,
        improveEpisodesPronunciation: Boolean
    )
    fun displayEpisodeTips(episodeId: Int, unitId: Int?)
    fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int)
    fun displayFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType?)
    fun displayFutureJourneyContentHint()
    fun displayGiftPurchaseScreen()
    fun displayHeader(isNewFlow: Boolean)
    fun displayInstantScrollToPosition(index: Int, isUnitItem: Boolean)
    fun displayJourneyFlowNotification(type: JourneyItemType)
    fun displayJourneyItems(items: List<JourneyItem>)
    fun displayJourneySettingsActivity()
    fun displayLeaderboard()
    fun displayLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Int?)
    fun displayLeaderboardResult(data: LeaderboardResultData)
    fun displayLoaderState(visible: Boolean)
    fun displayLockedJourneyContentHint()
    fun displayNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback)
    fun displayNextSections(items: List<JourneyNextSectionItem>)
    fun displayPaywall(source: Source)
    fun displayProfile(scrollToStreak: Boolean)
    fun displayPronunciation(packId: Int, unitId: Int?)
    fun displaySectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean)
    fun displaySectionsList()
    fun displaySmoothScrollToPosition(index: Int, isUnitItem: Boolean)
    fun displayStreakButton(currentStreak: Int, streakActivated: Boolean)
    fun displayStreakDayCompleted(streakProgress: StreakProgress)
    fun displayUnitCompleted(
        unitNumber: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    )
    fun displayWatchVideo(videoId: Int, unitId: Int?)
    fun displayWordsPractice(journeyItemId: Int, journeyWordsType: String)
    fun displayWordsToLearn(journeyItemId: Int)
    fun hideParentLoader()
    fun notifyFirstLoadCompleted()
    fun notifyFirstLoadStarted()
    fun preloadPreviewImages(imageUrls: List<String>)
}
