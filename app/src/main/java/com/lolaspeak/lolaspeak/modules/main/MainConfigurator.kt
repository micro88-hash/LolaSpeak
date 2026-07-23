package com.lolaspeak.lolaspeak.modules.main

import com.lolaspeak.lolaspeak.Application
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
    fun configure(activity: MainActivity) {
        val mainRouter = MainRouter(WeakReference(activity))
        val mainPresenter = MainPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            MainInteractor(
                mainPresenter,
                MainNetworking(NetworkApi.INSTANCE.service),
                LanguagesNetworking(NetworkApi.INSTANCE.service),
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                PaywallService(NetworkApi.INSTANCE.service),
                RemoteConfigService(),
                application.localStorage,
                activity.intent.data,
                getOpenedFromOnboardingLanguages(activity),
                getOpenedFromLogout(activity),
                getOpenJourneyTab(activity),
                getOpenWordsToLearn(activity)
            ),
            mainRouter
        )
    }

    private fun getOpenedFromOnboardingLanguages(activity: MainActivity): Boolean {
        return activity.intent.getBooleanExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, false)
    }

    private fun getOpenedFromLogout(activity: MainActivity): Boolean {
        return activity.intent.getBooleanExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, false)
    }

    private fun getOpenJourneyTab(activity: MainActivity): Boolean {
        return activity.intent.getBooleanExtra(MainActivity.OPEN_JOURNEY_TAB_EXTRA, false)
    }

    private fun getOpenWordsToLearn(activity: MainActivity): Boolean {
        return activity.intent.getBooleanExtra(MainActivity.OPEN_WORDS_TO_LEARN_EXTRA, false)
    }
}
