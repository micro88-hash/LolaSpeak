package com.lolaspeak.lolaspeak.modules.giftpurchase

import android.app.Application
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor
import com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking
import com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenter
import com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.io.Serializable
import java.lang.ref.WeakReference
object GiftPurchaseConfigurator {
    private var xi: ,
    private var giftPurchaseRouter: GiftPurchaseRouter
    private var giftPurchasePresenter: GiftPurchasePresenter
    private var application: Application
    private var application2: Application
    fun getSource(activity: GiftPurchaseActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
