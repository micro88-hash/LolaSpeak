package com.lolaspeak.lolaspeak.modules.practice.networking

import android.util.Log
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

class PracticeNetworking(
    private val apiService: NetworkApiService
) : PracticeNetworkingInput {

    override suspend fun getData(episodeId: Int): EpisodeData? {
        return try {
            apiService.getEpisode(episodeId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getData(episodeId: Int, unitId: Int): EpisodeData? {
        return try {
            apiService.getEpisodeFromJourney(episodeId, unitId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun pushPhraseProgress(data: PronunciationProgressRequestData) {
        try {
            apiService.savePhraseProgress(data)
        } catch (e: Exception) {
            Log.d("mtag", "pushPhraseProgress $e")
        }
    }

    override suspend fun saveEpisodesProgress(data: EpisodeProgressRequest) {
        try {
            apiService.saveEpisodesProgress(data)
        } catch (e: Exception) {
            Log.d("mtag", "saveEpisodesProgress $e")
        }
    }
}
