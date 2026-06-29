package com.lolaspeak.lolaspeak.modules.grammar.networking

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse
import kotlin.coroutines.Continuation
interface GrammarNetworkingInput {

    suspend fun getGrammarProgram(): Any
}
