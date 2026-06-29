package com.lolaspeak.lolaspeak.modules.practice.networking

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface PracticeNetworkingInput {

    suspend fun getData(i: Int, i2: Int): Any
    suspend fun getData(i: Int): Any
    suspend fun pushPhraseProgress(pronunciationProgressRequestData: PronunciationProgressRequestData): Any
    suspend fun saveEpisodesProgress(episodeProgressRequest: EpisodeProgressRequest): Any
}
