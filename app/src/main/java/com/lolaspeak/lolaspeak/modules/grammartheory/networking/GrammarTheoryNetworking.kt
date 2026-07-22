package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse

class GrammarTheoryNetworking(
    private val apiService: NetworkApiService
) : GrammarTheoryNetworkingInput {

    override suspend fun getGrammarTheoryById(id: Int): GrammarTheoryResponse? {
        return (try {
            apiService.getGrammarTheoryById(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarTheoryByIdAndProgramId(
        id: Int,
        programId: Int
    ): GrammarTheoryResponse? {
        return (try {
            apiService.getGrammarTheoryByIdAndProgramId(id, programId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarTheoryByAiContentId(id: Int): GrammarTheoryResponse? {
        return (try {
            apiService.getGrammarTheoryByAiContentId(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarTheoryProgress(id: Int): OkResponse? {
        return (try {
            apiService.postGrammarTheoryProgress(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse? {
        return (try {
            apiService.postGrammarHistory(request)
        } catch (e: Exception) {
            null
        })
    }
}
