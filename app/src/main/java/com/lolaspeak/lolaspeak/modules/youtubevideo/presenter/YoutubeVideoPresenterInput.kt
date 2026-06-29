package com.lolaspeak.lolaspeak.modules.youtubevideo.presenter



interface YoutubeVideoPresenterInput {

    fun close(): Unit
    fun presentVideo(videoId: String, videoCover: String): Unit
}
