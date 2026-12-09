package com.lolaspeak.lolaspeak.modules.guidedspeakingreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractor
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenter
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouter
import java.lang.ref.WeakReference

object GuidedSpeakingRewardConfigurator {

    fun configure(activity: GuidedSpeakingRewardActivity) {
        val guidedSpeakingRewardRouter = GuidedSpeakingRewardRouter(WeakReference(activity))
        val guidedSpeakingRewardPresenter = GuidedSpeakingRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GuidedSpeakingRewardInteractor(
                guidedSpeakingRewardPresenter,
                application.mixpanelAnalytics,
                getScore(activity),
                getPhrasesCount(activity),
                getCorrectMeaning(activity),
                getCorrectGrammar(activity)
            ),
            guidedSpeakingRewardRouter
        )
    }

    private fun getScore(activity: GuidedSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(GuidedSpeakingRewardActivity.SCORE_EXTRA, 0)
    }

    private fun getPhrasesCount(activity: GuidedSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(GuidedSpeakingRewardActivity.PHRASES_COUNT_EXTRA, 0)
    }

    private fun getCorrectMeaning(activity: GuidedSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(GuidedSpeakingRewardActivity.CORRECT_MEANING_EXTRA, 0)
    }

    private fun getCorrectGrammar(activity: GuidedSpeakingRewardActivity): Int {
        return activity.intent.getIntExtra(GuidedSpeakingRewardActivity.CORRECT_GRAMMAR_EXTRA, 0)
    }
}
