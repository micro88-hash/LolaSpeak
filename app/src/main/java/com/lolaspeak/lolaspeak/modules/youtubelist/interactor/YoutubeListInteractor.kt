package com.lolaspeak.lolaspeak.modules.youtubelist.interactor

import com.lolaspeak.lolaspeak.modules.youtubelist.networking.YoutubeListNetworkingInput
import com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class YoutubeListInteractor(
    private val presenter: YoutubeListPresenterInput,
    private val networking: YoutubeListNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : YoutubeListInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        launch(Dispatchers.IO) {
            val youtubeVideoData = networking.getYoutubeVideos()
            if (youtubeVideoData != null) {
                withContext(Dispatchers.Main) {
                    presenter.presentVideoList(youtubeVideoData.data)
                    presenter.presentLoaderState(false)
                }
            } else {
                close()
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestYoutubeVideo(youtubeVideo: YoutubeVideo) {
        presenter.presentYoutubeVideo(youtubeVideo)
    }
}
