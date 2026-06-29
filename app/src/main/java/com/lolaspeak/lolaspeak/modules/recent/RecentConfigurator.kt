package com.lolaspeak.lolaspeak.modules.recent

import android.app.Application
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity
import com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractor
import com.lolaspeak.lolaspeak.modules.recent.networking.RecentNetworking
import com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenter
import com.lolaspeak.lolaspeak.modules.recent.router.RecentRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object RecentConfigurator {
    private var xi: ,
    private var recentRouter: RecentRouter
    private var recentPresenter: RecentPresenter
    private var application: Application
    private var application2: Application
}
