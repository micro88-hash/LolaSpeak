package com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor

import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class StreakDayCompletedInteractor(
    private val presenter: StreakDayCompletedPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val streakProgress: StreakProgress?
) : StreakDayCompletedInteractorInput {

    override fun initialize() {
        if (streakProgress == null) {
            return
        }
        presenter.presentUserStreak(
            streakProgress.currentStreaksCount,
            streakProgress.lastWeek,
            streakProgress.challengeStreaksDays,
            streakProgress.challengeStreaksProgress
        )
    }

    override fun requestShareStreak() {
        if (streakProgress == null) {
            return
        }
        presenter.presentShareStreak(streakProgress.currentStreaksCount)
    }

    override fun requestContinue() {
        val reachedGoal = streakProgress?.reachedGoal
        if (reachedGoal != null) {
            presenter.presentStreakAward(reachedGoal)
        }
        close()
    }

    override fun close() {
        presenter.close()
    }
}
