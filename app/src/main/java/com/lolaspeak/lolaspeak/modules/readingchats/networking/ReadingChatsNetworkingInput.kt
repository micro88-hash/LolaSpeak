package com.lolaspeak.lolaspeak.modules.readingchats.networking

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse
import kotlin.coroutines.Continuation
interface ReadingChatsNetworkingInput {

    suspend fun getReadingChats(): Any
}
