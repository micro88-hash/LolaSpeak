package com.lolaspeak.lolaspeak.modules.cancelsubscription

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity
import com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor
import com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworking
import com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenter
import com.lolaspeak.lolaspeak.modules.cancelsubscription.router.CancelSubscriptionRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object CancelSubscriptionConfigurator {

    fun configure(activity: CancelSubscriptionActivity) {
        val router = CancelSubscriptionRouter(WeakReference(activity))
        val presenter = CancelSubscriptionPresenter(WeakReference(activity))
        val interactor = CancelSubscriptionInteractor(
            presenter,
            CancelSubscriptionNetworking(NetworkApi.INSTANCE.service),
            PaywallService(NetworkApi.INSTANCE.service),
            InternalAnalytics(WeakReference(activity))
        )
        activity.configure(interactor, router)
    }
}
