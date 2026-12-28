package com.lolaspeak.lolaspeak.modules.youtubelist.networking

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData

interface YoutubeListNetworkingInput {

    suspend fun getYoutubeVideos(): YoutubeVideoData?
}
