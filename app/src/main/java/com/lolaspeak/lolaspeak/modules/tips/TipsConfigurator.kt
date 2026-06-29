package com.lolaspeak.lolaspeak.modules.tips

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object TipsConfigurator {
    private var xi: ,
    private var tipsRouter: TipsRouter
    private var tipsPresenter: TipsPresenter
    private var application: Application
    private var application2: Application
    fun getEpisodeID(activity: TipsActivity): Int {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0)
    }
    fun getTipId(activity: TipsActivity): Int {
        return activity.getIntent().getIntExtra("TIP_ID_EXTRA", 0)
    }
    fun getUnitId(activity: TipsActivity): Integer {
        val intExtra: Int = activity.getIntent().getIntExtra("UNIT_ID_EXTRA", 0)
        if (intExtra == 0) {
        return null
        return Integer.valueOf(intExtra)
    }
    fun getSource(activity: TipsActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
    fun getTipsSource(activity: TipsActivity): TipsSource {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(TipsActivity.TIPS_SOURCE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.tips.model.TipsSource")
        return (TipsSource) serializableExtra
    }
    fun getTipsData(activity: TipsActivity): TipsData {
        return (TipsData) activity.getIntent().getParcelableExtra(TipsActivity.TIPS_DATA_EXTRA)
    }
    fun getShowSettings(activity: TipsActivity): Boolean {
        return activity.getIntent().getBooleanExtra(TipsActivity.SHOW_SETTINGS_EXTRA, true)
    }
    fun getShowFavorites(activity: TipsActivity): Boolean {
        return activity.getIntent().getBooleanExtra(TipsActivity.SHOW_FAVORITES_EXTRA, true)
    }
}
