package com.lolaspeak.lolaspeak.modules.readingchats.networking

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse

interface ReadingChatsNetworkingInput {
    suspend fun getReadingChats(): ReadingChatsResponse?
}
