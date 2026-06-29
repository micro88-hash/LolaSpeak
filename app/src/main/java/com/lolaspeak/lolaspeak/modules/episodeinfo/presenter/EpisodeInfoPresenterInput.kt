package com.lolaspeak.lolaspeak.modules.episodeinfo.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface EpisodeInfoPresenterInput {

    fun closeActivity(): Unit
    fun presentAchievement(item: AchievementItem): Unit
    fun presentButtons(episode: EpisodeInfoData): Unit
    fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun presentOscar(episodeId: Int): Unit
    fun presentPractice(episodeId: Int, source: Source): Unit
    fun presentPronunciation(episodeId: Int): Unit
    fun presentReview(episode: EpisodeInfoData): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentTips(episodeId: Int): Unit
}
