package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface PronunciationNetworkingInput {

    suspend fun getAiPronunciationList(i: Int): Any
    suspend fun getPhrasesByEpisode(i: Int): Any
    suspend fun getPhrasesByPack(i: Int): Any
    suspend fun savePhraseProgress(pronunciationProgressRequestData: PronunciationProgressRequestData): Any
}
