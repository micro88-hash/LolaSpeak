package com.lolaspeak.lolaspeak.modules.grammarreward.interactor

import com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

class GrammarRewardInteractor(
    private val presenter: GrammarRewardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val quality: Int,
    private val nextPracticeAvailable: Boolean
) : GrammarRewardInteractorInput, CoroutineScope by MainScope() {

    override fun notifyProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentTitle(quality)
        presenter.presentProgressCompletedAudio()
    }

    override fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }

    override fun requestInitialData() {
        presenter.presentQuality(quality)
        presenter.presentButtons(nextPracticeAvailable)
    }

    override fun requestToCloseActivity() {
        presenter.closeActivity()
    }

    override fun requestToRepeat() {
        presenter.presentTryAgain()
    }

    override fun requestToContinue() {
        if (nextPracticeAvailable) {
            presenter.presentNextPractice()
            return
        }
        presenter.closeActivity()
    }
}
