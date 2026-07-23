package com.lolaspeak.lolaspeak.modules.youtubevideo.interactor

import com.lolaspeak.lolaspeak.modules.youtubevideo.presenter.YoutubeVideoPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

class YoutubeVideoInteractor(
    private val presenter: YoutubeVideoPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val videoId: String,
    private val videoCover: String
) : YoutubeVideoInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        if (videoId.isNotEmpty()) {
            presenter.presentVideo(videoId, videoCover)
            return
        }
        close()
    }

    override fun close() {
        presenter.close()
    }
}
