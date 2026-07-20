package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

class PronunciationNetworking(
    private val apiService: NetworkApiService,
) : PronunciationNetworkingInput {

    override suspend fun getPhrasesByPack(packId: Int): PronunciationPhrasesData? {
        return try {
            apiService.getPhrasesByPack(packId, PhrasesPackSource.SPEAK)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getPhrasesByEpisode(episodeId: Int): PronunciationPhrasesData? {
        return try {
            apiService.getPhrasesByEpisode(episodeId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getAiPronunciationList(packId: Int): PronunciationPhrasesData? {
        return try {
            apiService.getAiPronunciationList(packId)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun savePhraseProgress(data: PronunciationProgressRequestData) {
        try {
            apiService.savePhraseProgress(data)
        } catch (e: Exception) {
        }
    }
}
