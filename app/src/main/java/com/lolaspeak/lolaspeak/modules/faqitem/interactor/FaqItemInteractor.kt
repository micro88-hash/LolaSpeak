package com.lolaspeak.lolaspeak.modules.faqitem.interactor

import com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenterInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class FaqItemInteractor : FaqItemInteractorInput, CoroutineScope {
    private var k: ,
    private val faqItem: FaqItem
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: FaqItemPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FaqItemInteractor(presenter: FaqItemPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, faqItem: FaqItem): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        faqItem = faqItem
    }
    fun initialize(): Unit {
        if (faqItem != null) {
        launch(this, Dispatchers.getIO(), null, FaqItemInteractor$initialize$1(this, null), 2, null)
        presenter.presentFaqItem(faqItem)
        } else {
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
}
