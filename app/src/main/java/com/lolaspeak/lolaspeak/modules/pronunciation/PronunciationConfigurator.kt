package com.lolaspeak.lolaspeak.modules.pronunciation

import com.lolaspeak.lolaspeak.Application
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
import java.lang.ref.WeakReference

object PronunciationConfigurator {

    fun configure(activity: PronunciationActivity) {
        val pronunciationRouter = PronunciationRouter(WeakReference(activity))
        val pronunciationPresenter = PronunciationPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            PronunciationInteractor(
                pronunciationPresenter,
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                getEpisodeId(activity),
                getPackId(activity),
                getUnitId(activity),
                getIsAiContent(activity),
                Recognizer(activity, true),
                PronunciationService(application.localStorage.isBeginnerModel),
                PronunciationNetworking(NetworkApi.INSTANCE.service),
                RemoteConfigService(),
                application.localStorage,
                application.proxy,
                getSource(activity),
            ),
            pronunciationRouter,
        )
    }

    private fun getPackId(activity: PronunciationActivity): Int {
        return activity.intent.getIntExtra("PACK_ID_EXTRA", 0)
    }

    private fun getEpisodeId(activity: PronunciationActivity): Int {
        return activity.intent.getIntExtra("EPISODE_ID_EXTRA", 0)
    }

    private fun getUnitId(activity: PronunciationActivity): Int? {
        val unitId = activity.intent.getIntExtra("UNIT_ID_EXTRA", 0)
        return if (unitId == 0) null else unitId
    }

    private fun getIsAiContent(activity: PronunciationActivity): Boolean {
        return activity.intent.getBooleanExtra("IS_AI_CONTENT_EXTRA", false)
    }

    private fun getSource(activity: PronunciationActivity): Source {
        return activity.intent.getSerializableExtra("ACTIVITY_SOURCE_EXTRA") as Source
    }
}
