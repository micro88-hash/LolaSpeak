package com.lolaspeak.lolaspeak.modules.wordsreward.networking

import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse
import kotlin.coroutines.Continuation
interface WordsRewardNetworkingInput {

    suspend fun retrieveWordsPracticeStatistics(wordsPracticeStatisticsRequest: WordsPracticeStatisticsRequest): Any
}
