package com.lolaspeak.lolaspeak.modules.episodeinfo.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface EpisodeInfoRouterInput {

    fun close(): Unit
    fun openAchievement(item: AchievementItem): Unit
    fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun openOscar(episodeId: Int): Unit
    fun openPractice(episodeId: Int, source: Source): Unit
    fun openPronunciation(episodeId: Int): Unit
    fun openReview(episode: EpisodeInfoData): Unit
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun openTips(episodeId: Int): Unit
}
