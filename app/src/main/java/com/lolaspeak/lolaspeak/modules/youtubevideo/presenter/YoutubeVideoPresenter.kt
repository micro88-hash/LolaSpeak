package com.lolaspeak.lolaspeak.modules.youtubevideo.presenter

import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivityInput
import java.lang.ref.WeakReference
class YoutubeVideoPresenter : YoutubeVideoPresenterInput {
    private var xi: ,
    fun YoutubeVideoPresenter(activity: WeakReference<YoutubeVideoActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val youtubeVideoActivityInput: YoutubeVideoActivityInput = activity.get()
        if (youtubeVideoActivityInput != null) {
        youtubeVideoActivityInput.close()
    }
    fun presentVideo(videoId: String, videoCover: String): Unit {
        val youtubeVideoActivityInput: YoutubeVideoActivityInput = activity.get()
        if (youtubeVideoActivityInput != null) {
        youtubeVideoActivityInput.displayVideo(videoId, videoCover)
    }
}
