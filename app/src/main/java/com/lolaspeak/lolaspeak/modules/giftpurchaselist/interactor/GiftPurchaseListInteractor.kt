package com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor

import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworkingInput
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter.GiftPurchaseListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GiftPurchaseListInteractor(
    private val presenter: GiftPurchaseListPresenterInput,
    private val networking: GiftPurchaseListNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : GiftPurchaseListInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        launch(Dispatchers.IO) {
            val giftPurchaseList = networking.getGiftPurchaseList()
            if (giftPurchaseList != null) {
                withContext(Dispatchers.Main) {
                    presenter.presentGiftPurchaseList(giftPurchaseList.purchases)
                    presenter.presentLoaderState(false)
                }
            } else {
                close()
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestActivationCodeShare(item: GiftPurchase) {
        presenter.presentActivationCodeShare(item.totalMonths, item.code)
    }
}
