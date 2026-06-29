package com.lolaspeak.lolaspeak.modules.youtubevideo.interactor

import com.lolaspeak.lolaspeak.modules.youtubevideo.presenter.YoutubeVideoPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
class YoutubeVideoInteractor : YoutubeVideoInteractorInput, CoroutineScope {
    private var xi: ,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: YoutubeVideoPresenterInput
    private val videoCover: String
    private val videoId: String
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun YoutubeVideoInteractor(presenter: YoutubeVideoPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, videoId: String, videoCover: String): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        videoId = videoId
        videoCover = videoCover
    }
    fun initialize(): Unit {
        if (videoId.length() > 0) {
        presenter.presentVideo(videoId, videoCover)
        } else {
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
}
