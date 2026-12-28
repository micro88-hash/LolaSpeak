package com.lolaspeak.lolaspeak.modules.settings

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworking
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworking
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity
import com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking
import com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenter
import com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object SettingsConfigurator {

    fun configure(activity: SettingsActivity) {
        val settingsPresenter = SettingsPresenter(WeakReference(activity))
        val settingsRouter = SettingsRouter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            SettingsInteractor(
                settingsPresenter,
                SettingsNetworking(NetworkApi.INSTANCE.service),
                EnglishLevelNetworking(NetworkApi.INSTANCE.service),
                GiftPurchaseListNetworking(NetworkApi.INSTANCE.service),
                JourneyNetworking(NetworkApi.INSTANCE.service),
                FamilyPlanListNetworking(NetworkApi.INSTANCE.service),
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                PaywallService(NetworkApi.INSTANCE.service),
                application.localStorage,
                RemoteConfigService(),
                getMenuType(activity)
            ),
            settingsRouter
        )
    }

    private fun getMenuType(activity: SettingsActivity): SettingsMenuType {
        return activity.intent.getSerializableExtra(SettingsActivity.MENU_TYPE_EXTRA) as SettingsMenuType
    }
}
