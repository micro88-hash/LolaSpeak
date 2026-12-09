package com.lolaspeak.lolaspeak.modules.grammar.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse

class GrammarNetworking(
    private val apiService: BackendService
) : GrammarNetworkingInput {

    override suspend fun getGrammarProgram(): GrammarProgramResponse? {
        return try {
            apiService.getGrammarProgram()
        } catch (e: Exception) {
            null
        }
    }
}
