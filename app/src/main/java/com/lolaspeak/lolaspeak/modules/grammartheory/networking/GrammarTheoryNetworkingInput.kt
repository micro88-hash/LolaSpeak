package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse
import kotlin.coroutines.Continuation
interface GrammarTheoryNetworkingInput {

    suspend fun getGrammarTheoryByAiContentId(i: Int): Any
    suspend fun getGrammarTheoryById(i: Int): Any
    suspend fun getGrammarTheoryByIdAndProgramId(i: Int, i2: Int): Any
    suspend fun postGrammarHistory(grammarHistoryRequest: GrammarHistoryRequest): Any
    suspend fun postGrammarTheoryProgress(i: Int): Any
}
