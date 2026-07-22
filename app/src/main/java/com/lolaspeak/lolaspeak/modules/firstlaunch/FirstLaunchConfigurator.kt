package com.lolaspeak.lolaspeak.modules.firstlaunch

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking
import com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenter
import com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object FirstLaunchConfigurator {
    fun configure(activity: FirstLaunchActivity) {
        val firstLaunchRouter = FirstLaunchRouter(WeakReference(activity))
        val firstLaunchPresenter = FirstLaunchPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FirstLaunchInteractor(
                firstLaunchPresenter,
                InternalAnalytics(WeakReference(activity)),
                application.mixpanelAnalytics,
                application.localStorage,
                FirstLaunchNetworking(NetworkApi.INSTANCE.service),
                RemoteConfigService(),
                PaywallService(NetworkApi.INSTANCE.service),
                FirstLaunchHelper(activity)
            ),
            firstLaunchRouter
        )
    }
}
