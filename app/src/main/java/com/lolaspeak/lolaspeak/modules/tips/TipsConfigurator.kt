package com.lolaspeak.lolaspeak.modules.tips

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking
import com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenter
import com.lolaspeak.lolaspeak.modules.tips.router.TipsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import java.lang.ref.WeakReference

object TipsConfigurator {

    fun configure(activity: TipsActivity) {
        val tipsRouter = TipsRouter(WeakReference(activity))
        val tipsPresenter = TipsPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            TipsInteractor(
                tipsPresenter,
                TipsNetworking(NetworkApi.INSTANCE.service),
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                application.localStorage,
                application.proxy,
                Recognizer(activity, true),
                getTipId(activity),
                getUnitId(activity),
                getEpisodeID(activity),
                getSource(activity),
                getTipsSource(activity),
                getTipsData(activity),
                getShowSettings(activity),
                getShowFavorites(activity),
            ),
            tipsRouter,
        )
    }

    private fun getEpisodeID(activity: TipsActivity): Int {
        return activity.intent.getIntExtra("EPISODE_ID_EXTRA", 0)
    }

    private fun getTipId(activity: TipsActivity): Int {
        return activity.intent.getIntExtra("TIP_ID_EXTRA", 0)
    }

    private fun getUnitId(activity: TipsActivity): Int? {
        val unitId = activity.intent.getIntExtra("UNIT_ID_EXTRA", 0)
        return unitId.takeIf { it != 0 }
    }

    private fun getSource(activity: TipsActivity): Source {
        return activity.intent.getSerializableExtra("ACTIVITY_SOURCE_EXTRA") as Source
    }

    private fun getTipsSource(activity: TipsActivity): TipsSource {
        return activity.intent.getSerializableExtra("TIPS_SOURCE_EXTRA") as TipsSource
    }

    private fun getTipsData(activity: TipsActivity): TipsData? {
        return activity.intent.getParcelableExtra("TIPS_DATA_EXTRA")
    }

    private fun getShowSettings(activity: TipsActivity): Boolean {
        return activity.intent.getBooleanExtra("SHOW_SETTINGS_EXTRA", true)
    }

    private fun getShowFavorites(activity: TipsActivity): Boolean {
        return activity.intent.getBooleanExtra("SHOW_FAVORITES_EXTRA", true)
    }
}
