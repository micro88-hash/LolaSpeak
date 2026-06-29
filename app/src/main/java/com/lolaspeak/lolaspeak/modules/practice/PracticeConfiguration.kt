package com.lolaspeak.lolaspeak.modules.practice

import android.app.Application
import android.net.Uri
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
import java.io.Serializable
import java.lang.ref.WeakReference
object PracticeConfiguration {
    private var xi: ,
    private var practiceRouter: PracticeRouter
    private var practicePresenter: PracticePresenter
    private var recognizer: Recognizer
    private var application: Application
    private var application2: Application
    fun getEpisodeId(activity: PracticeActivity): Int {
        val data: Uri = activity.getIntent().getData()
        if (data == null) {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0)
        val lastPathSegment: String = data.getLastPathSegment()
        if (lastPathSegment != null) {
        return Integer.parseInt(lastPathSegment)
        return -1
    }
    fun getUnitId(activity: PracticeActivity): Integer {
        val intExtra: Int = activity.getIntent().getIntExtra("UNIT_ID_EXTRA", 0)
        if (intExtra == 0) {
        return null
        return Integer.valueOf(intExtra)
    }
    fun isOscarMode(activity: PracticeActivity): Boolean {
        return activity.getIntent().getBooleanExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, false)
    }
    fun getUseReadAndSpeakMode(activity: PracticeActivity): Boolean {
        return activity.getIntent().getBooleanExtra(PracticeActivity.USE_READ_AND_SPEAK_MODE_EXTRA, false)
    }
    fun getImproveEpisodesPronunciation(activity: PracticeActivity): Boolean {
        return activity.getIntent().getBooleanExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", true)
    }
    fun getSource(activity: PracticeActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        val source: Source = serializableExtra instanceof Source ? (Source) serializableExtra : null
        val source: return == null ? Source.DEEP_LINK : source
    }
}
