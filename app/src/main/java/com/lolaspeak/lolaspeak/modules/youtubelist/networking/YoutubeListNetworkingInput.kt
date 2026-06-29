package com.lolaspeak.lolaspeak.modules.youtubelist.networking

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData
import kotlin.coroutines.Continuation
interface YoutubeListNetworkingInput {

    suspend fun getYoutubeVideos(): Any
}
