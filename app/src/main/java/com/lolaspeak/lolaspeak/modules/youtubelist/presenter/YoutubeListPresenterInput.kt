package com.lolaspeak.lolaspeak.modules.youtubelist.presenter

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

interface YoutubeListPresenterInput {

    fun close(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentVideoList(items: List<YoutubeVideo>): Unit
    fun presentYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
