package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse
import kotlin.coroutines.Continuation
interface GrammarSpeakingNetworkingInput {

    suspend fun deleteGrammarSpeaking(i: Int): Any
    suspend fun getGrammarSpeaking(i: Int, i2: Int): Any
    suspend fun getGrammarSpeaking(i: Int): Any
    suspend fun postGrammarHistory(grammarHistoryRequest: GrammarHistoryRequest): Any
    suspend fun postGrammarSpeakingProgress(i: Int, grammarSpeakingProgressRequest: GrammarSpeakingProgressRequest): Any
    suspend fun putGrammarSpeakingCompare(i: Int, grammarSpeakingCompareRequest: GrammarSpeakingCompareRequest): Any
}
