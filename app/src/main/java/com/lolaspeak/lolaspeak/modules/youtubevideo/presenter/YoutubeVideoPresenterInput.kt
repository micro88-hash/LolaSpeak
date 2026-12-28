package com.lolaspeak.lolaspeak.modules.youtubevideo.presenter

interface YoutubeVideoPresenterInput {

    fun close()
    fun presentVideo(videoId: String, videoCover: String)
}
