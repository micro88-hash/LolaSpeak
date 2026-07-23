package com.lolaspeak.lolaspeak.modules.youtubelist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData

class YoutubeListNetworking(
    private val apiService: NetworkApiService
) : YoutubeListNetworkingInput {

    override suspend fun getYoutubeVideos(): YoutubeVideoData? {
        return try {
            apiService.getYoutubeVideos()
        } catch (e: Exception) {
            null
        }
    }
}
