package com.lolaspeak.lolaspeak.modules.wordsreward.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse

class WordsRewardNetworking(
    private val apiService: NetworkApiService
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
