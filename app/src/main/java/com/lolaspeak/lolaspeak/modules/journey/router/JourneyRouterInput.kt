package com.lolaspeak.lolaspeak.modules.journey.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface JourneyRouterInput {

    fun hideParentLoader(): Unit
    fun notifyFirstLoadCompleted(): Unit
    fun notifyFirstLoadStarted(): Unit
    fun openAchievement(achievement: AchievementItem): Unit
    fun openChatPractice(launcher: ActivityResultLauncher<Intent>, chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit
    fun openCompetitionStart(): Unit
    fun openDailyWordsWidgetModal(): Unit
    fun openEpisode(launcher: ActivityResultLauncher<Intent>, episodeId: Int, unitId: Integer, nonPauseMode: Boolean, useReadAndSpeakMode: Boolean, improveEpisodesPronunciation: Boolean): Unit
    fun openEpisodeTips(launcher: ActivityResultLauncher<Intent>, episodeId: Int, unitId: Integer): Unit
    fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun openFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType): Unit
    fun openFutureJourneyContentHint(): Unit
    fun openGiftPurchaseScreen(): Unit
    fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>): Unit
    fun openLeaderboard(): Unit
    fun openLeaderboardResult(data: LeaderboardResultData): Unit
    fun openLockedJourneyContentHint(): Unit
    fun openNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback): Unit
    fun openPaywall(source: Source): Unit
    fun openProfile(scrollToStreak: Boolean): Unit
    fun openPronunciation(launcher: ActivityResultLauncher<Intent>, packId: Int, unitId: Integer): Unit
    fun openSectionsList(launcher: ActivityResultLauncher<Intent>): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openUnitCompleted(unitNumber: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit
    fun openWatchVideo(launcher: ActivityResultLauncher<Intent>, videoId: Int, unitId: Integer): Unit
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int, journeyWordsType: String): Unit
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int): Unit
}
