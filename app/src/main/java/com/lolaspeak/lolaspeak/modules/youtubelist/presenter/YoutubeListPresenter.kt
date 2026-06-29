package com.lolaspeak.lolaspeak.modules.youtubelist.presenter

import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.lang.ref.WeakReference
import java.util.List
class YoutubeListPresenter : YoutubeListPresenterInput {
    private var xi: ,
    fun YoutubeListPresenter(activity: WeakReference<YoutubeListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val youtubeListActivityInput: YoutubeListActivityInput = activity.get()
        if (youtubeListActivityInput != null) {
        youtubeListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val youtubeListActivityInput: YoutubeListActivityInput = activity.get()
        if (youtubeListActivityInput != null) {
        youtubeListActivityInput.displayLoaderState(visible)
    }
    fun presentVideoList(items: List<YoutubeVideo>): Unit {
        val youtubeListActivityInput: YoutubeListActivityInput = activity.get()
        if (youtubeListActivityInput != null) {
        youtubeListActivityInput.displayVideoList(items)
    }
    fun presentYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        val youtubeListActivityInput: YoutubeListActivityInput = activity.get()
        if (youtubeListActivityInput != null) {
        youtubeListActivityInput.displayYoutubeVideo(youtubeVideo)
    }
}
