package com.lolaspeak.lolaspeak.modules.firstlaunch

import android.app.Application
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
    private var xi: ,
    private var firstLaunchRouter: FirstLaunchRouter
    private var firstLaunchPresenter: FirstLaunchPresenter
    private var application: Application
    private var application2: Application
}
