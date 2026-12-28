package com.lolaspeak.lolaspeak.modules.youtubevideo.presenter

import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivityInput
import java.lang.ref.WeakReference

class YoutubeVideoPresenter(
    private val activity: WeakReference<YoutubeVideoActivityInput>
) : YoutubeVideoPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentVideo(videoId: String, videoCover: String) {
        activity.get()?.displayVideo(videoId, videoCover)
    }
}
