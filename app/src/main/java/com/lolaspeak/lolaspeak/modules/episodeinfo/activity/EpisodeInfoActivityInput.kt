package com.lolaspeak.lolaspeak.modules.episodeinfo.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface EpisodeInfoActivityInput {

    fun closeActivity(): Unit
    fun displayAchievement(item: AchievementItem): Unit
    fun displayButtons(title: String, list: List<EpisodeInfoItem>): Unit
    fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit
    fun displayLoader(): Unit
    fun displayOscar(episodeId: Int): Unit
    fun displayPractice(episodeId: Int, source: Source): Unit
    fun displayPronunciation(episodeId: Int): Unit
    fun displayReview(episode: EpisodeInfoData): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayTips(episodeId: Int): Unit
}
