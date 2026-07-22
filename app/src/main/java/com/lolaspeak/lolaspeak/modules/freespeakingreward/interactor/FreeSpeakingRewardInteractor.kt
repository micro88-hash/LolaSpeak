package com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FreeSpeakingRewardInteractor(
    private val presenter: FreeSpeakingRewardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val paywallService: PaywallServiceInput,
    private val score: Int,
    private val wordsSpoken: Int,
    private val nativeness: Int,
    private val level: String,
    private val available: Boolean,
    private val totalTasks: Int,
    private val completedTasks: Int
) : FreeSpeakingRewardInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        presenter.presentScores(score, nativeness, level)
        presenter.presentTasks(totalTasks, completedTasks)
        presenter.presentWordsSpoken(wordsSpoken)
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun requestToRepeat() {
        launch(Dispatchers.IO) {
            val subscriptionData = paywallService.getSubscriptionData()
            withContext(Dispatchers.Main) {
                if (!subscriptionData.isSubscribed) {
                    if (available) {
                        presenter.presentTryAgain()
                    } else {
                        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
                        if (paywallType != null) {
                            if (paywallType != PaywallType.NONE) {
                                if (paywallType == PaywallType.WINBACK_OFFER) {
                                    presenter.presentWinbackOffer()
                                } else {
                                    presenter.presentPaywall()
                                }
                            }
                        }
                    }
                } else {
                    presenter.presentTryAgain()
                }
            }
        }
    }

    override fun notifyProgressAnimationEnd() {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
}
