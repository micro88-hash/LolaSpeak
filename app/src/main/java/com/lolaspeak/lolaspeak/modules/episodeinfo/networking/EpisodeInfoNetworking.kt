package com.lolaspeak.lolaspeak.modules.episodeinfo.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo

class EpisodeInfoNetworking(
    private val apiService: NetworkApiService,
) : EpisodeInfoNetworkingInput {

    override suspend fun getEpisodeInfo(episodeId: Int): EpisodeInfoData? {
        return try {
            apiService.getEpisodeInfo(episodeId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo? {
        return try {
            apiService.checkCourseIsCompleted(courseId)
        } catch (e: Exception) {
            null
        }
    }
}
