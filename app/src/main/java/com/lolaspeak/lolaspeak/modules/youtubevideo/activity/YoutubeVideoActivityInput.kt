package com.lolaspeak.lolaspeak.modules.youtubevideo.activity

interface YoutubeVideoActivityInput {

    fun close()
    fun displayVideo(videoId: String, videoCover: String)
}
