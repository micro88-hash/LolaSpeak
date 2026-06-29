package com.lolaspeak.lolaspeak.modules.phrasepacklist.networking

import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse
import kotlin.coroutines.Continuation
interface PhrasePackListNetworkingInput {

    suspend fun getPhrasePacks(): Any
}
