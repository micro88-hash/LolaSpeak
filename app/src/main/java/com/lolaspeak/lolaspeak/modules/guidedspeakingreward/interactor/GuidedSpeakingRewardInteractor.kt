package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
class GuidedSpeakingRewardInteractor : GuidedSpeakingRewardInteractorInput, CoroutineScope {
    private var xi: ,
    private val correctGrammar: Int
    private val correctMeaning: Int
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val phrasesCount: Int
    private val presenter: GuidedSpeakingRewardPresenterInput
    private val score: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GuidedSpeakingRewardInteractor(presenter: GuidedSpeakingRewardPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, i: Int, i2: Int, i3: Int, i4: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        score = i
        phrasesCount = i2
        correctMeaning = i3
        correctGrammar = i4
    }
    fun initialize(): Unit {
        presenter.presentInitialData(phrasesCount)
        launch(this, null, null, GuidedSpeakingRewardInteractor$initialize$1(this, null), 3, null)
    }
    fun requestToClose(): Unit {
        presenter.close()
    }
    fun requestToRepeat(): Unit {
        presenter.presentTryAgain()
    }
    fun notifyProgressAnimationEnd(): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
}
