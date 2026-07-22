package com.lolaspeak.lolaspeak.modules.recent

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity
import com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractor
import com.lolaspeak.lolaspeak.modules.recent.networking.RecentNetworking
import com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenter
import com.lolaspeak.lolaspeak.modules.recent.router.RecentRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object RecentConfigurator {

    fun configure(activity: RecentActivity) {
        val recentRouter = RecentRouter(WeakReference(activity))
        val recentPresenter = RecentPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            RecentInteractor(
                recentPresenter,
                RecentNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                PaywallService(NetworkApi.INSTANCE.service)
            ),
            recentRouter
        )
    }
}
