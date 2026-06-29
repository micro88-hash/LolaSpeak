package com.lolaspeak.lolaspeak.modules.giftpurchaselist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor.GiftPurchaseListInteractor
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworking
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter.GiftPurchaseListPresenter
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object GiftPurchaseListConfigurator {
    private var xi: ,
    private var giftPurchaseListRouter: GiftPurchaseListRouter
    private var giftPurchaseListPresenter: GiftPurchaseListPresenter
    private var application: Application
}
