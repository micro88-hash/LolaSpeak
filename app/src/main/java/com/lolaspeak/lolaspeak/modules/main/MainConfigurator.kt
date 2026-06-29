package com.lolaspeak.lolaspeak.modules.main

import android.app.Application
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor
import com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenter
import com.lolaspeak.lolaspeak.modules.main.router.MainRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference
object MainConfigurator {
    private var xi: ,
    private var mainRouter: MainRouter
    private var mainPresenter: MainPresenter
    private var application: Application
    private var application2: Application
    fun getOpenedFromOnboardingLanguages(activity: MainActivity): Boolean {
        return activity.getIntent().getBooleanExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, false)
    }
    fun getOpenedFromLogout(activity: MainActivity): Boolean {
        return activity.getIntent().getBooleanExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, false)
    }
    fun getOpenJourneyTab(activity: MainActivity): Boolean {
        return activity.getIntent().getBooleanExtra(MainActivity.OPEN_JOURNEY_TAB_EXTRA, false)
    }
    fun getOpenWordsToLearn(activity: MainActivity): Boolean {
        return activity.getIntent().getBooleanExtra(MainActivity.OPEN_WORDS_TO_LEARN_EXTRA, false)
    }
}
