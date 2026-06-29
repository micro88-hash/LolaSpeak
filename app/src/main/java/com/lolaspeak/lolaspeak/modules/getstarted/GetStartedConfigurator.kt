package com.lolaspeak.lolaspeak.modules.getstarted

import android.app.Application
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity
import com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractor
import com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenter
import com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference
object GetStartedConfigurator {
    private var xi: ,
    private var getStartedRouter: GetStartedRouter
    private var getStartedPresenter: GetStartedPresenter
    private var application: Application
}
