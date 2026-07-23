package com.lolaspeak.lolaspeak.modules.giftpurchaselist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor.GiftPurchaseListInteractor
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworking
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter.GiftPurchaseListPresenter
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object GiftPurchaseListConfigurator {
    fun configure(activity: GiftPurchaseListActivity) {
        val giftPurchaseListRouter = GiftPurchaseListRouter(WeakReference(activity))
        val giftPurchaseListPresenter = GiftPurchaseListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GiftPurchaseListInteractor(
                giftPurchaseListPresenter,
                GiftPurchaseListNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics
            ),
            giftPurchaseListRouter
        )
    }
}
