package com.lolaspeak.lolaspeak.modules.grammar.networking

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse

interface GrammarNetworkingInput {

    suspend fun getGrammarProgram(): GrammarProgramResponse?
}
