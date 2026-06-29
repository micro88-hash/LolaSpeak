package com.lolaspeak.lolaspeak.modules.youtubevideo.activity



interface YoutubeVideoActivityInput {

    fun close(): Unit
    fun displayVideo(videoId: String, videoCover: String): Unit
}
