package com.lolaspeak.lolaspeak.modules.inbox.networking

import com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData
import kotlin.coroutines.Continuation
interface InboxNetworkingInput {

    suspend fun fetchInboxData(): Any
}
