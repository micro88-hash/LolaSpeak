package com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor

import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworkingInput
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter.GiftPurchaseListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GiftPurchaseListInteractor : GiftPurchaseListInteractorInput, CoroutineScope {
    private var xi: ,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: GiftPurchaseListNetworkingInput
    private val presenter: GiftPurchaseListPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GiftPurchaseListInteractor(presenter: GiftPurchaseListPresenterInput, networking: GiftPurchaseListNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, GiftPurchaseListInteractor$initialize$1(this, null), 2, null)
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestActivationCodeShare(item: GiftPurchase): Unit {
        presenter.presentActivationCodeShare(item.getTotalMonths(), item.getCode())
    }
}
