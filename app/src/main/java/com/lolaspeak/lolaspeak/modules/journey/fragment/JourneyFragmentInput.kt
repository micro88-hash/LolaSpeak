package com.lolaspeak.lolaspeak.modules.journey.fragment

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
interface JourneyFragmentInput {

    fun displayAchievement(achievement: AchievementItem): Unit
    fun displayChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit
    fun displayCompetitionStart(): Unit
    fun displayCurrentPosition(): Unit
    fun displayCurrentSectionName(currentSectionName: String): Unit
    fun displayDailyWordsWidgetModal(): Unit
    fun displayEpisode(episodeId: Int, unitId: Integer, nonPauseMode: Boolean, useReadAndSpeakMode: Boolean, improveEpisodesPronunciation: Boolean): Unit
    fun displayEpisodeTips(episodeId: Int, unitId: Integer): Unit
    fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun displayFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType): Unit
    fun displayFutureJourneyContentHint(): Unit
    fun displayGiftPurchaseScreen(): Unit
    fun displayHeader(isNewFlow: Boolean): Unit
    fun displayInstantScrollToPosition(index: Int, isUnitItem: Boolean): Unit
    fun displayJourneyFlowNotification(type: JourneyItemType): Unit
    fun displayJourneyItems(items: List<JourneyItem>): Unit
    fun displayJourneySettingsActivity(): Unit
    fun displayLeaderboard(): Unit
    fun displayLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Integer): Unit
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLockedJourneyContentHint(): Unit
    fun displayNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback): Unit
    fun displayNextSections(items: List<JourneyNextSectionItem>): Unit
    fun displayPaywall(source: Source): Unit
    fun displayProfile(scrollToStreak: Boolean): Unit
    fun displayPronunciation(packId: Int, unitId: Integer): Unit
    fun displaySectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean): Unit
    fun displaySectionsList(): Unit
    fun displaySmoothScrollToPosition(index: Int, isUnitItem: Boolean): Unit
    fun displayStreakButton(currentStreak: Int, streakActivated: Boolean): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayUnitCompleted(unitNumber: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit
    fun displayWatchVideo(videoId: Int, unitId: Integer): Unit
    fun displayWordsPractice(journeyItemId: Int, journeyWordsType: String): Unit
    fun displayWordsToLearn(journeyItemId: Int): Unit
    fun hideParentLoader(): Unit
    fun notifyFirstLoadCompleted(): Unit
    fun notifyFirstLoadStarted(): Unit
    fun preloadPreviewImages(imageUrls: List<String>): Unit
}
