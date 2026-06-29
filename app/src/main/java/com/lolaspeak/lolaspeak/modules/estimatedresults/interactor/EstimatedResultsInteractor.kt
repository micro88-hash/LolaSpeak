package com.lolaspeak.lolaspeak.modules.estimatedresults.interactor

import com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class EstimatedResultsInteractor : EstimatedResultsInteractorInput, CoroutineScope {
    private var xi: ,
    private val age: String
    private var currentIndex: Int
    private val engagementRate: Float
    private val how: Integer
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val pagesCount: Int
    private val paywallService: PaywallServiceInput
    private val practiceGoal: PracticeGoal
    private val presenter: EstimatedResultsPresenterInput
    private val userLevel: String
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun EstimatedResultsInteractor(presenter: EstimatedResultsPresenterInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, paywallService: PaywallServiceInput, practiceGoal: PracticeGoal, f: Float, str: String, num: Integer, userLevel: String): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        paywallService = paywallService
        practiceGoal = practiceGoal
        engagementRate = f
        age = str
        how = num
        userLevel = userLevel
        pagesCount = 4
    }
    fun initialize(): Unit {
        presenter.presentEstimatedResults(practiceGoal)
    }
    fun requestNext(): Unit {
        if (currentIndex == pagesCount - 1) {
        trackOnboardingFinishedEvent()
        checkPaywallAndClose()
        } else {
        presenter.presentNext()
    }
    fun requestPrevious(): Unit {
        presenter.presentPrevious()
    }
    fun onPageSelected(position: Int): Unit {
        currentIndex = position
    }
    fun trackOnboardingFinishedEvent(): Unit {
        launch(this, Dispatchers.getIO(), null, EstimatedResultsInteractor$trackOnboardingFinishedEvent$1(this, null), 2, null)
    }
    fun checkPaywallAndClose(): Unit {
        PaywallType paywallType
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
        paywallType = PaywallType.NONE
        if (paywallType != PaywallType.NONE) {
        presenter.presentPaywall()
        } else {
        close()
    }
    fun close(): Unit {
        presenter.closeActivity()
    }
}
