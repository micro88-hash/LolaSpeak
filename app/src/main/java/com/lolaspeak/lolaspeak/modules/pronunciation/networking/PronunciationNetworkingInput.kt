package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

interface PronunciationNetworkingInput {
    suspend fun getPhrasesByPack(packId: Int): PronunciationPhrasesData?
    suspend fun getPhrasesByEpisode(episodeId: Int): PronunciationPhrasesData?
    suspend fun getAiPronunciationList(packId: Int): PronunciationPhrasesData?
    suspend fun savePhraseProgress(data: PronunciationProgressRequestData)
}
