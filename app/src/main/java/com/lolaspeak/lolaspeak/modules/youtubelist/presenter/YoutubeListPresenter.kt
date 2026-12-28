package com.lolaspeak.lolaspeak.modules.youtubelist.presenter

import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.lang.ref.WeakReference

class YoutubeListPresenter(
    private val activity: WeakReference<YoutubeListActivityInput>
) : YoutubeListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentVideoList(items: List<YoutubeVideo>) {
        activity.get()?.displayVideoList(items)
    }

    override fun presentYoutubeVideo(youtubeVideo: YoutubeVideo) {
        activity.get()?.displayYoutubeVideo(youtubeVideo)
    }
}
