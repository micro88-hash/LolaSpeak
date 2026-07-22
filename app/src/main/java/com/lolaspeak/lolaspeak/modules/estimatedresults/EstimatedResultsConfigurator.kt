package com.lolaspeak.lolaspeak.modules.estimatedresults

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractor
import com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenter
import com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object EstimatedResultsConfigurator {

    fun configure(activity: EstimatedResultsActivity) {
        val estimatedResultsRouter = EstimatedResultsRouter(WeakReference(activity))
        val estimatedResultsPresenter = EstimatedResultsPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            EstimatedResultsInteractor(
                estimatedResultsPresenter,
                application.localStorage,
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                PaywallService(NetworkApi.INSTANCE.service),
                getPracticeGoal(activity),
                getEngagementRate(activity),
                getAge(activity),
                getHow(activity),
                getUserLevel(activity)
            ),
            estimatedResultsRouter
        )
    }

    private fun getPracticeGoal(activity: EstimatedResultsActivity): PracticeGoal {
        val practiceGoal = activity.intent.getSerializableExtra(EstimatedResultsActivity.PRACTICE_GOAL_EXTRA) as? PracticeGoal
        return practiceGoal ?: PracticeGoal.MINUTES_15
    }

    private fun getEngagementRate(activity: EstimatedResultsActivity): Float {
        return activity.intent.getFloatExtra(EstimatedResultsActivity.ENGAGEMENT_RATE_EXTRA, 0f)
    }

    private fun getAge(activity: EstimatedResultsActivity): String? {
        return activity.intent.getStringExtra(EstimatedResultsActivity.AGE_EXTRA)
    }

    private fun getHow(activity: EstimatedResultsActivity): Int? {
        return if (activity.intent.hasExtra(EstimatedResultsActivity.HOW_EXTRA)) {
            activity.intent.getIntExtra(EstimatedResultsActivity.HOW_EXTRA, 0)
        } else {
            null
        }
    }

    private fun getUserLevel(activity: EstimatedResultsActivity): String {
        return activity.intent.getStringExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA) ?: ""
    }
}
