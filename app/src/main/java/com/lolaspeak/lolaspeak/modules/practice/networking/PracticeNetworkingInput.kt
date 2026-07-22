package com.lolaspeak.lolaspeak.modules.practice.networking

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData

interface PracticeNetworkingInput {
    suspend fun getData(episodeId: Int): EpisodeData?
    suspend fun getData(episodeId: Int, unitId: Int): EpisodeData?
    suspend fun pushPhraseProgress(data: PronunciationProgressRequestData)
    suspend fun saveEpisodesProgress(data: EpisodeProgressRequest)
}
