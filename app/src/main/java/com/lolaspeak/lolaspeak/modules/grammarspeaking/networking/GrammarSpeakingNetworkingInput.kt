package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse

interface GrammarSpeakingNetworkingInput {
    suspend fun getGrammarSpeaking(id: Int, programId: Int): GrammarSpeakingResponse?
    suspend fun getGrammarSpeaking(id: Int): GrammarSpeakingResponse?
    suspend fun deleteGrammarSpeaking(id: Int): OkResponse?
    suspend fun postGrammarSpeakingProgress(
        taskId: Int,
        request: GrammarSpeakingProgressRequest
    ): GrammarSpeakingProgressResponse?
    suspend fun putGrammarSpeakingCompare(
        taskId: Int,
        request: GrammarSpeakingCompareRequest
    ): GrammarSpeakingCompareResponse?
    suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse?
}
