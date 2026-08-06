package com.lolaspeak.lolaspeak.modules.review.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData

class ReviewNetworking(
    private val apiService: BackendService
) : ReviewNetworkingInput {

    override suspend fun getEpisodeData(episodeId: Int): EpisodeData? {
        return try {
            apiService.getEpisode(episodeId)
        } catch (e: Exception) {
            null
        }
    }
}
