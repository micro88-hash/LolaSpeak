package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GuidedSpeakingRewardInteractor(
    private val presenter: GuidedSpeakingRewardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val score: Int,
    private val phrasesCount: Int,
    private val correctMeaning: Int,
    private val correctGrammar: Int
) : GuidedSpeakingRewardInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        presenter.presentInitialData(phrasesCount)
        launch {
            delay(500)
            presenter.presentScore(score, phrasesCount, correctMeaning, correctGrammar)
        }
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun requestToRepeat() {
        presenter.presentTryAgain()
    }

    override fun notifyProgressAnimationEnd() {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
}
