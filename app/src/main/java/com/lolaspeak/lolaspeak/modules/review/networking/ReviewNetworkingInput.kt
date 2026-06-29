package com.lolaspeak.lolaspeak.modules.review.networking

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import kotlin.coroutines.Continuation
interface ReviewNetworkingInput {

    suspend fun getEpisodeData(i: Int): Any
}
