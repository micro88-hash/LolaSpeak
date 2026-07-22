package com.lolaspeak.lolaspeak.modules.freespeakingreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor
import com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenter
import com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object FreeSpeakingRewardConfigurator {

    fun configure(activity: FreeSpeakingRewardActivity) {
        val router = FreeSpeakingRewardRouter(WeakReference(activity))
        val presenter = FreeSpeakingRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FreeSpeakingRewardInteractor(
                presenter,
                application.mixpanelAnalytics,
                PaywallService(NetworkApi.INSTANCE.service),
                getScore(activity),
                getWordsSpoken(activity),
                getNativeness(activity),
                getLevel(activity),
                getAvailable(activity),
                getTotalTasks(activity),
                getCompletedTasks(activity)
            ),
            router
        )
    }

    private fun getScore(activity: FreeSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(FreeSpeakingRewardActivity.SCORE_EXTRA, 0)
    }

    private fun getWordsSpoken(activity: FreeSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(FreeSpeakingRewardActivity.WORDS_SPOKEN_EXTRA, 0)
    }

    private fun getNativeness(activity: FreeSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(FreeSpeakingRewardActivity.NATIVENESS_EXTRA, 0)
    }

    private fun getLevel(activity: FreeSpeakingRewardActivity): String {
        return activity.intent.getStringExtra(FreeSpeakingRewardActivity.LEVEL_EXTRA) ?: "A1"
    }

    private fun getAvailable(activity: FreeSpeakingRewardActivity): Boolean {
        return activity.intent.getBooleanExtra(FreeSpeakingRewardActivity.AVAILABLE_EXTRA, false)
    }

    private fun getTotalTasks(activity: FreeSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(FreeSpeakingRewardActivity.TOTAL_TASKS_EXTRA, 0)
    }

    private fun getCompletedTasks(activity: FreeSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(FreeSpeakingRewardActivity.COMPLETED_TASKS_EXTRA, 0)
    }
}
