package com.lolaspeak.lolaspeak.modules.journey.presenter

import com.lolaspeak.lolaspeak.components.FiveStarRateModal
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
import java.util.List
interface JourneyPresenterInput {

    fun hideParentLoader(): Unit
    fun notifyFirstLoadCompleted(): Unit
    fun notifyFirstLoadStarted(): Unit
    fun preloadPreviewImages(imageUrls: List<String>): Unit
    fun presentAchievement(achievement: AchievementItem): Unit
    fun presentChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit
    fun presentCompetitionStart(): Unit
    fun presentCurrentPosition(): Unit
    fun presentCurrentSectionName(currentSectionName: String): Unit
    fun presentDailyWordsWidgetModal(): Unit
    fun presentEpisode(episodeId: Int, unitId: Integer, nonPauseMode: Boolean, useReadAndSpeakMode: Boolean, improveEpisodesPronunciation: Boolean): Unit
    fun presentEpisodeTips(episodeId: Int, unitId: Integer): Unit
    fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun presentFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType): Unit
    fun presentFutureJourneyContentHint(): Unit
    fun presentGiftPurchaseScreen(): Unit
    fun presentHeader(isNewFlow: Boolean): Unit
    fun presentInstantScrollToPosition(index: Int, isUnitItem: Boolean): Unit
    fun presentJourneyFlowNotification(type: JourneyItemType): Unit
    fun presentJourneyItems(items: List<JourneyItem>): Unit
    fun presentJourneySettingsActivity(): Unit
    fun presentLeaderboard(): Unit
    fun presentLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Integer): Unit
    fun presentLeaderboardResult(data: LeaderboardResultData): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLockedJourneyContentHint(): Unit
    fun presentNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback): Unit
    fun presentNextSections(items: List<JourneyNextSectionItem>): Unit
    fun presentPaywall(source: Source): Unit
    fun presentProfile(scrollToStreak: Boolean): Unit
    fun presentPronunciation(packId: Int, unitId: Integer): Unit
    fun presentSectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean): Unit
    fun presentSectionsList(): Unit
    fun presentSmoothScrollToPosition(index: Int, isUnitItem: Boolean): Unit
    fun presentStreakButton(currentStreak: Int, streakActivated: Boolean): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentUnitCompleted(unitNumber: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit
    fun presentWatchVideo(videoId: Int, unitId: Integer): Unit
    fun presentWordsPractice(journeyItemId: Int, journeyWordsType: String): Unit
    fun presentWordsToLearn(journeyItemId: Int): Unit
}
