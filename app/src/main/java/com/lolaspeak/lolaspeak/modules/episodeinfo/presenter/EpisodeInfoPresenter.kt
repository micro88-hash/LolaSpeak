package com.lolaspeak.lolaspeak.modules.episodeinfo.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class EpisodeInfoPresenter : EpisodeInfoPresenterInput {
    private var xi: ,
    fun EpisodeInfoPresenter(activity: WeakReference<EpisodeInfoActivityInput>): public {
        activity = activity
    }
    fun presentButtons(r22: EpisodeInfoData): Unit {
        /*
        Method dump skipped, instructions count: 560
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenter.presentButtons(com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData):void")
    }
    fun presentPractice(episodeId: Int, source: Source): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayPractice(episodeId, source)
    }
    fun presentTips(episodeId: Int): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayTips(episodeId)
    }
    fun presentOscar(episodeId: Int): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayOscar(episodeId)
    }
    fun presentReview(episode: EpisodeInfoData): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayReview(episode)
    }
    fun presentPronunciation(episodeId: Int): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayPronunciation(episodeId)
    }
    fun presentAchievement(item: AchievementItem): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayAchievement(item)
    }
    fun presentFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayFeedbackModal(dialogKind, episodeId, courseId)
    }
    fun closeActivity(): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.closeActivity()
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val episodeInfoActivityInput: EpisodeInfoActivityInput = activity.get()
        if (episodeInfoActivityInput != null) {
        episodeInfoActivityInput.displayStreakDayCompleted(streakProgress)
    }
}
