package com.lolaspeak.lolaspeak.modules.familyplanadd.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.familyplanadd.networking.FamilyPlanAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class FamilyPlanAddInteractor : FamilyPlanAddInteractorInput, CoroutineScope {
    private var xi: ,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: FamilyPlanAddNetworkingInput
    private val presenter: FamilyPlanAddPresenterInput
    private val requestInProgress: AtomicBoolean
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FamilyPlanAddInteractor(presenter: FamilyPlanAddPresenterInput, networking: FamilyPlanAddNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        requestInProgress = AtomicBoolean(false)
    }
    fun requestAddAccount(text: String): Unit {
        if (requestInProgress.get()) {
        return
        val obj: String = trim((CharSequence) text).toString()
        if (ValidationHelper.INSTANCE.isValidEmail(obj)) {
        presenter.presentButtonLoader(true)
        presenter.presentHideKeyboard()
        launch(this, Dispatchers.getIO(), null, FamilyPlanAddInteractor$requestAddAccount$1(this, obj, null), 2, null)
        return
        presenter.presentIncorrectEmailBanner()
    }
    fun close(): Unit {
        presenter.close()
    }
}
