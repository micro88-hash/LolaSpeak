package com.lolaspeak.lolaspeak.modules.giftpurchase

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor
import com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking
import com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenter
import com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object GiftPurchaseConfigurator {
    fun configure(activity: GiftPurchaseActivity) {
        val giftPurchaseRouter = GiftPurchaseRouter(WeakReference(activity))
        val giftPurchasePresenter = GiftPurchasePresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GiftPurchaseInteractor(
                giftPurchasePresenter,
                GiftPurchaseNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                getSource(activity)
            ),
            giftPurchaseRouter
        )
    }

    private fun getSource(activity: GiftPurchaseActivity): Source =
        activity.intent.getSerializableExtra(GiftPurchaseActivity.ACTIVITY_SOURCE_EXTRA) as Source
}
