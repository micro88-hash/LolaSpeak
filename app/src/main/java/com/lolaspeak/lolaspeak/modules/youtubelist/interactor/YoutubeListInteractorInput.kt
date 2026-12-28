package com.lolaspeak.lolaspeak.modules.youtubelist.interactor

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

interface YoutubeListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
