package com.lolaspeak.lolaspeak.modules.journeysettings

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworking
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenter
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

object JourneySettingsConfigurator {

    fun configure(activity: JourneySettingsActivity) {
        val router = JourneySettingsRouter(WeakReference(activity))
        val presenter = JourneySettingsPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = JourneySettingsInteractor(
            presenter,
            JourneySettingsNetworking(NetworkApi.INSTANCE.service),
            application.mixpanelAnalytics,
            InternalAnalyticsV2(WeakReference(activity)),
            getSource(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getSource(activity: JourneySettingsActivity): Source {
        return activity.intent.getSerializableExtra(JourneySettingsActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }
}
