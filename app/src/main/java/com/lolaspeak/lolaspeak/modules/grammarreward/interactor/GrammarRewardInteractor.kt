package com.lolaspeak.lolaspeak.modules.grammarreward.interactor

import com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
class GrammarRewardInteractor : GrammarRewardInteractorInput, CoroutineScope {
    private var xi: ,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val nextPracticeAvailable: Boolean
    private val presenter: GrammarRewardPresenterInput
    private val quality: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GrammarRewardInteractor(presenter: GrammarRewardPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, i: Int, z: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        quality = i
        nextPracticeAvailable = z
    }
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentTitle(quality)
        presenter.presentProgressCompletedAudio()
    }
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
    fun requestInitialData(): Unit {
        presenter.presentQuality(quality)
        presenter.presentButtons(nextPracticeAvailable)
    }
    fun requestToCloseActivity(): Unit {
        presenter.closeActivity()
    }
    fun requestToRepeat(): Unit {
        presenter.presentTryAgain()
    }
    fun requestToContinue(): Unit {
        if (nextPracticeAvailable) {
        presenter.presentNextPractice()
        } else {
        presenter.closeActivity()
    }
}
