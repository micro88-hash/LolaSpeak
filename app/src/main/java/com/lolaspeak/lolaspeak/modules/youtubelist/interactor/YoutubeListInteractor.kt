package com.lolaspeak.lolaspeak.modules.youtubelist.interactor

import com.lolaspeak.lolaspeak.modules.youtubelist.networking.YoutubeListNetworkingInput
import com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class YoutubeListInteractor : YoutubeListInteractorInput, CoroutineScope {
    private var xi: ,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: YoutubeListNetworkingInput
    private val presenter: YoutubeListPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun YoutubeListInteractor(presenter: YoutubeListPresenterInput, networking: YoutubeListNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, YoutubeListInteractor$initialize$1(this, null), 2, null)
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        presenter.presentYoutubeVideo(youtubeVideo)
    }
}
