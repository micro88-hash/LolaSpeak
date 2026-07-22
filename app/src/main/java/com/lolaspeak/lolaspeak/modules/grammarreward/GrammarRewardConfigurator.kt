package com.lolaspeak.lolaspeak.modules.grammarreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractor
import com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenter
import com.lolaspeak.lolaspeak.modules.grammarreward.router.GrammarRewardRouter
import java.lang.ref.WeakReference

object GrammarRewardConfigurator {
    fun configure(activity: GrammarRewardActivity) {
        val grammarRewardRouter = GrammarRewardRouter(WeakReference(activity))
        val grammarRewardPresenter = GrammarRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GrammarRewardInteractor(
                grammarRewardPresenter,
                application.mixpanelAnalytics,
                getQuality(activity),
                getNextPracticeAvailable(activity)
            ),
            grammarRewardRouter
        )
    }

    private fun getQuality(activity: GrammarRewardActivity): Int {
        return activity.intent.getIntExtra(GrammarRewardActivity.QUALITY_EXTRA, 0)
    }

    private fun getNextPracticeAvailable(activity: GrammarRewardActivity): Boolean {
        return activity.intent.getBooleanExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, false)
    }
}
