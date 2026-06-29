package com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor

import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
class StreakDayCompletedInteractor : StreakDayCompletedInteractorInput {
    private var xi: ,
    private val presenter: StreakDayCompletedPresenterInput
    private val streakProgress: StreakProgress
    fun StreakDayCompletedInteractor(presenter: StreakDayCompletedPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, streakProgress: StreakProgress): public {
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        streakProgress = streakProgress
    }
    fun initialize(): Unit {
        val streakProgress: StreakProgress = streakProgress
        if (streakProgress == null) {
        return
        presenter.presentUserStreak(streakProgress.getCurrentStreaksCount(), streakProgress.getLastWeek(), streakProgress.getChallengeStreaksDays(), streakProgress.getChallengeStreaksProgress())
    }
    fun requestShareStreak(): Unit {
        val streakProgress: StreakProgress = streakProgress
        if (streakProgress == null) {
        return
        presenter.presentShareStreak(streakProgress.getCurrentStreaksCount())
    }
    fun requestContinue(): Unit {
        val streakProgress: StreakProgress = streakProgress
        if ((streakProgress != null ? streakProgress.getReachedGoal() : null) != null) {
        presenter.presentStreakAward(streakProgress.getReachedGoal())
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
}
