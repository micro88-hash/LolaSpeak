package com.lolaspeak.lolaspeak.modules.pronunciation

import android.app.Application
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor
import com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenter
import com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.io.Serializable
import java.lang.ref.WeakReference
object PronunciationConfigurator {
    private var xi: ,
    private var pronunciationRouter: PronunciationRouter
    private var pronunciationPresenter: PronunciationPresenter
    private var application: Application
    private var application2: Application
    fun getPackId(activity: PronunciationActivity): Int {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0)
    }
    fun getEpisodeId(activity: PronunciationActivity): Int {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0)
    }
    fun getUnitId(activity: PronunciationActivity): Integer {
        val intExtra: Int = activity.getIntent().getIntExtra("UNIT_ID_EXTRA", 0)
        if (intExtra == 0) {
        return null
        return Integer.valueOf(intExtra)
    }
    fun getIsAiContent(activity: PronunciationActivity): Boolean {
        return activity.getIntent().getBooleanExtra("IS_AI_CONTENT_EXTRA", false)
    }
    fun getSource(activity: PronunciationActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
