package com.lolaspeak.lolaspeak.modules.practice

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity
import com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor
import com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking
import com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenter
import com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object PracticeConfiguration {
    fun configure(activity: PracticeActivity) {
        val practiceRouter = PracticeRouter(WeakReference(activity))
        val practicePresenter = PracticePresenter(WeakReference(activity))
        val recognizer = Recognizer(activity, false)
        val application = activity.application as Application
        activity.configure(
            PracticeInteractor(
                practicePresenter,
                recognizer,
                PronunciationService(false),
                PracticeNetworking(NetworkApi.INSTANCE.service),
                getEpisodeId(activity),
                getUnitId(activity),
                isOscarMode(activity),
                getUseReadAndSpeakMode(activity),
                getImproveEpisodesPronunciation(activity),
                getSource(activity),
                RemoteConfigService(),
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                application.localStorage,
                application.proxy
            ),
            practiceRouter
        )
    }

    private fun getEpisodeId(activity: PracticeActivity): Int {
        val data = activity.intent.data
        if (data == null) {
            return activity.intent.getIntExtra(PracticeActivity.EPISODE_ID_EXTRA, 0)
        }
        val lastPathSegment = data.lastPathSegment
        if (lastPathSegment != null) {
            return Integer.parseInt(lastPathSegment)
        }
        return -1
    }

    private fun getUnitId(activity: PracticeActivity): Int? {
        val unitId = activity.intent.getIntExtra(PracticeActivity.UNIT_ID_EXTRA, 0)
        if (unitId == 0) {
            return null
        }
        return unitId
    }

    private fun isOscarMode(activity: PracticeActivity): Boolean {
        return activity.intent.getBooleanExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, false)
    }

    private fun getUseReadAndSpeakMode(activity: PracticeActivity): Boolean {
        return activity.intent.getBooleanExtra(PracticeActivity.USE_READ_AND_SPEAK_MODE_EXTRA, false)
    }

    private fun getImproveEpisodesPronunciation(activity: PracticeActivity): Boolean {
        return activity.intent.getBooleanExtra(PracticeActivity.IMPROVE_EPISODES_PRONUNCIATION_EXTRA, true)
    }

    private fun getSource(activity: PracticeActivity): Source {
        val source = activity.intent.getSerializableExtra(PracticeActivity.ACTIVITY_SOURCE_EXTRA)
        return if (source is Source) source else Source.DEEP_LINK
    }
}
