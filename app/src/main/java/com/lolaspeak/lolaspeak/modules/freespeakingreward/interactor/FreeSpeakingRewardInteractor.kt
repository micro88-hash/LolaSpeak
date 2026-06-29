package com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class FreeSpeakingRewardInteractor : FreeSpeakingRewardInteractorInput, CoroutineScope {
    private var xi: ,
    private val available: Boolean
    private val completedTasks: Int
    private val level: String
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val nativeness: Int
    private val paywallService: PaywallServiceInput
    private val presenter: FreeSpeakingRewardPresenterInput
    private val score: Int
    private val totalTasks: Int
    private val wordsSpoken: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FreeSpeakingRewardInteractor(presenter: FreeSpeakingRewardPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, paywallService: PaywallServiceInput, i: Int, i2: Int, i3: Int, level: String, z: Boolean, i4: Int, i5: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        paywallService = paywallService
        score = i
        wordsSpoken = i2
        nativeness = i3
        level = level
        available = z
        totalTasks = i4
        completedTasks = i5
    }
    fun initialize(): Unit {
        presenter.presentScores(score, nativeness, level)
        presenter.presentTasks(totalTasks, completedTasks)
        presenter.presentWordsSpoken(wordsSpoken)
    }
    fun requestToClose(): Unit {
        presenter.close()
    }
    fun requestToRepeat(): Unit {
        launch(this, Dispatchers.getIO(), null, FreeSpeakingRewardInteractor$requestToRepeat$1(this, null), 2, null)
    }
    fun notifyProgressAnimationEnd(): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
}
