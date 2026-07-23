package com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter

import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivityInput
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import java.lang.ref.WeakReference

class GiftPurchaseListPresenter(
    private val activity: WeakReference<GiftPurchaseListActivityInput>
) : GiftPurchaseListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentGiftPurchaseList(purchases: List<GiftPurchase>) {
        activity.get()?.displayGiftPurchaseList(purchases)
    }

    override fun presentActivationCodeShare(totalMonths: Int, code: String) {
        activity.get()?.displayActivationCodeShare(totalMonths, code)
    }
}
