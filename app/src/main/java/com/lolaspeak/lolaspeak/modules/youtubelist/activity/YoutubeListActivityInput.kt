package com.lolaspeak.lolaspeak.modules.youtubelist.activity

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.util.List
interface YoutubeListActivityInput {

    fun close(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayVideoList(items: List<YoutubeVideo>): Unit
    fun displayYoutubeVideo(youtubeVideo: YoutubeVideo): Unit
}
