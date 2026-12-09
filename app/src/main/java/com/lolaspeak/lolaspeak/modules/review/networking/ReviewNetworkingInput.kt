package com.lolaspeak.lolaspeak.modules.review.networking

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData

interface ReviewNetworkingInput {
    suspend fun getEpisodeData(episodeId: Int): EpisodeData?
}
