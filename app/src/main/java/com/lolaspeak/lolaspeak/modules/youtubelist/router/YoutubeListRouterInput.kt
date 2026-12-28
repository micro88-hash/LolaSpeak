package com.lolaspeak.lolaspeak.modules.youtubelist.router

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

interface YoutubeListRouterInput {

    fun close(): Unit
    fun openYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
