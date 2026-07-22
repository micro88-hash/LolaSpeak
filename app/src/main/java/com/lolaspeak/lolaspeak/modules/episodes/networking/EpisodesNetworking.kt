package com.lolaspeak.lolaspeak.modules.episodes.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData

class EpisodesNetworking(
    private val apiService: NetworkApiService
) : EpisodesNetworkingInput {

    override suspend fun getCourse(id: Int): CourseData? {
        return try {
            apiService.getCourse(id)
        } catch (e: Exception) {
            null
        }
    }
}
