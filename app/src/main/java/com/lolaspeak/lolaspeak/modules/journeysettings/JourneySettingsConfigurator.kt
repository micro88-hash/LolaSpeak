package com.lolaspeak.lolaspeak.modules.journeysettings

import android.app.Application
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworking
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenter
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.io.Serializable
import java.lang.ref.WeakReference
object JourneySettingsConfigurator {
    private var xi: ,
    private var journeySettingsRouter: JourneySettingsRouter
    private var journeySettingsPresenter: JourneySettingsPresenter
    private var application: Application
    fun getSource(activity: JourneySettingsActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
