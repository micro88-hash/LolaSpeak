package com.lolaspeak.lolaspeak.modules.journey.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.components.FiveStarRateModal.JourneyItemTypeSettingsMode
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface JourneyRouterInput {

    fun hideParentLoader()
    fun notifyFirstLoadCompleted()
    fun notifyFirstLoadStarted()
    fun openAchievement(achievement: AchievementItem)
    fun openChatPractice(
        launcher: ActivityResultLauncher<Intent>,
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean
    )
    fun openCompetitionStart()
    fun openDailyWordsWidgetModal()
    fun openEpisode(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        unitId: Int?,
        nonPauseMode: Boolean,
        useReadAndSpeakMode: Boolean,
        improveEpisodesPronunciation: Boolean
    )
    fun openEpisodeTips(launcher: ActivityResultLauncher<Intent>, episodeId: Int, unitId: Int?)
    fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int)
    fun openFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType?)
    fun openFutureJourneyContentHint()
    fun openGiftPurchaseScreen()
    fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>)
    fun openLeaderboard()
    fun openLeaderboardResult(data: LeaderboardResultData)
    fun openLockedJourneyContentHint()
    fun openNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback)
    fun openPaywall(source: Source)
    fun openProfile(scrollToStreak: Boolean)
    fun openPronunciation(launcher: ActivityResultLauncher<Intent>, packId: Int, unitId: Int?)
    fun openSectionsList(launcher: ActivityResultLauncher<Intent>)
    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openUnitCompleted(
        unitNumber: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    )
    fun openWatchVideo(launcher: ActivityResultLauncher<Intent>, videoId: Int, unitId: Int?)
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int, journeyWordsType: String)
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int)
}
