package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse

class GrammarSpeakingNetworking(
    private val apiService: NetworkApiService
) : GrammarSpeakingNetworkingInput {

    override suspend fun getGrammarSpeaking(id: Int, programId: Int): GrammarSpeakingResponse? {
        return (try {
            apiService.getGrammarSpeaking(id, programId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getGrammarSpeaking(id: Int): GrammarSpeakingResponse? {
        return (try {
            apiService.getGrammarSpeaking(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun deleteGrammarSpeaking(id: Int): OkResponse? {
        return (try {
            apiService.deleteGrammarSpeaking(id)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun postGrammarSpeakingProgress(
        taskId: Int,
        request: GrammarSpeakingProgressRequest
    ): GrammarSpeakingProgressResponse? {
        return (try {
            apiService.postGrammarSpeakingProgress(taskId, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun putGrammarSpeakingCompare(
        taskId: Int,
        request: GrammarSpeakingCompareRequest
    ): GrammarSpeakingCompareResponse? {
        return (try {
            apiService.putGrammarSpeakingCompare(taskId, request)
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
