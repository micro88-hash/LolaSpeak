package com.lolaspeak.lolaspeak.modules.wordsreward.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse

class WordsRewardNetworking(
    private val apiService: BackendService
) : WordsRewardNetworkingInput {

    override suspend fun retrieveWordsPracticeStatistics(
        request: WordsPracticeStatisticsRequest
    ): WordsPracticeStatisticsResponse? {
        return try {
            apiService.retrieveWordsPracticeStatistics(request)
        } catch (e: Exception) {
            null
        }
    }
}
