package com.lolaspeak.lolaspeak.modules.episodeinfo.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface EpisodeInfoActivityInput {

    fun displayButtons(title: String, list: List<EpisodeInfoItem>): Unit
    fun displayPractice(episodeId: Int, source: Source): Unit
    fun displayTips(episodeId: Int): Unit
    fun displayOscar(episodeId: Int): Unit
    fun displayLoader(): Unit
    fun displayReview(episode: EpisodeInfoData): Unit
    fun displayPronunciation(episodeId: Int): Unit
    fun displayAchievement(item: AchievementItem): Unit
    fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun closeActivity(): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
}
