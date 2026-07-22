package com.lolaspeak.lolaspeak.modules.estimatedresults.interactor

import com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class EstimatedResultsInteractor(
    private val presenter: EstimatedResultsPresenterInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val paywallService: PaywallServiceInput,
    private val practiceGoal: PracticeGoal,
    private val engagementRate: Float,
    private val age: String?,
    private val how: Int?,
    private val userLevel: String,
) : EstimatedResultsInteractorInput, CoroutineScope by MainScope() {

    private var currentIndex = 0
    private val pagesCount = 4

    override fun initialize() {
        presenter.presentEstimatedResults(practiceGoal)
    }

    override fun requestNext() {
        if (currentIndex == pagesCount - 1) {
            trackOnboardingFinishedEvent()
            checkPaywallAndClose()
        } else {
            presenter.presentNext()
        }
    }

    override fun requestPrevious() {
        presenter.presentPrevious()
    }

    override fun onPageSelected(position: Int) {
        currentIndex = position
    }

    private fun trackOnboardingFinishedEvent() {
        launch(Dispatchers.IO) {
            val onboardingTime =
                (System.currentTimeMillis() - localStorage.lastLaunchTimeMillis) / 1000f
            internalAnalyticsV2.onboardingFinished(
                onboardingTime,
                engagementRate,
                age ?: "",
                how ?: 0,
                userLevel,
                practiceGoal.minutesPerDay,
                localStorage.notificationIsEnabled,
                localStorage.currentLanguage,
            )
        }
    }

    private fun checkPaywallAndClose() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: PaywallType.NONE
        if (paywallType != PaywallType.NONE) {
            presenter.presentPaywall()
        } else {
            close()
        }
    }

    private fun close() {
        presenter.closeActivity()
    }
}
