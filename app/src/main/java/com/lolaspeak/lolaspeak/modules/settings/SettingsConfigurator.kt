package com.lolaspeak.lolaspeak.modules.settings

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object SettingsConfigurator {
    private var xi: ,
    private var settingsPresenter: SettingsPresenter
    private var settingsRouter: SettingsRouter
    private var application: Application
    private var application2: Application
    fun getMenuType(activity: SettingsActivity): SettingsMenuType {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(SettingsActivity.MENU_TYPE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType")
        return (SettingsMenuType) serializableExtra
    }
}
