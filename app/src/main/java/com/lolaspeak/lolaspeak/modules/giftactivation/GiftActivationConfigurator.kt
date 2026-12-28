package com.lolaspeak.lolaspeak.modules.giftactivation

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor
import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworking
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenter
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object GiftActivationConfigurator {

    fun configure(activity: GiftActivationActivity) {
        val router = GiftActivationRouter(WeakReference(activity))
        val presenter = GiftActivationPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = GiftActivationInteractor(
            presenter,
            GiftActivationNetworking(NetworkApi.INSTANCE.service),
            RemoteConfigService(),
            application.mixpanelAnalytics
        )
        activity.configure(interactor, router)
    }
}
