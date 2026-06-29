package com.lolaspeak.lolaspeak.modules.estimatedresults

import android.app.Application
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractor
import com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenter
import com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.io.Serializable
import java.lang.ref.WeakReference
object EstimatedResultsConfigurator {
    private var xi: ,
    private var estimatedResultsRouter: EstimatedResultsRouter
    private var estimatedResultsPresenter: EstimatedResultsPresenter
    private var application: Application
    private var application2: Application
    fun getPracticeGoal(activity: EstimatedResultsActivity): PracticeGoal {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(EstimatedResultsActivity.PRACTICE_GOAL_EXTRA)
        val practiceGoal: PracticeGoal = serializableExtra instanceof PracticeGoal ? (PracticeGoal) serializableExtra : null
        val practiceGoal: return == null ? PracticeGoal.MINUTES_15 : practiceGoal
    }
    fun getEngagementRate(activity: EstimatedResultsActivity): Float {
        return activity.getIntent().getFloatExtra(EstimatedResultsActivity.ENGAGEMENT_RATE_EXTRA, 0.0f)
    }
    fun getAge(activity: EstimatedResultsActivity): String {
        return activity.getIntent().getStringExtra(EstimatedResultsActivity.AGE_EXTRA)
    }
    fun getHow(activity: EstimatedResultsActivity): Integer {
        if (activity.getIntent().hasExtra(EstimatedResultsActivity.HOW_EXTRA)) {
        return Integer.valueOf(activity.getIntent().getIntExtra(EstimatedResultsActivity.HOW_EXTRA, 0))
        return null
    }
    fun getUserLevel(activity: EstimatedResultsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
}
