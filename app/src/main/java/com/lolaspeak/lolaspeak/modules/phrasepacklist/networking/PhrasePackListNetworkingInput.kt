package com.lolaspeak.lolaspeak.modules.phrasepacklist.networking

import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse

interface PhrasePackListNetworkingInput {
    suspend fun getPhrasePacks(): PhrasePacksResponse?
}
