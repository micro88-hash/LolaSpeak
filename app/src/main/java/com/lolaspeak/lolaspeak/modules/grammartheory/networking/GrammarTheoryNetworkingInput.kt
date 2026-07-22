package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse

interface GrammarTheoryNetworkingInput {
    suspend fun getGrammarTheoryById(id: Int): GrammarTheoryResponse?
    suspend fun getGrammarTheoryByIdAndProgramId(id: Int, programId: Int): GrammarTheoryResponse?
    suspend fun getGrammarTheoryByAiContentId(id: Int): GrammarTheoryResponse?
    suspend fun postGrammarTheoryProgress(id: Int): OkResponse?
    suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse?
}
