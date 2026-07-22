package com.lolaspeak.lolaspeak.modules.inbox.networking

import com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData

interface InboxNetworkingInput {

    suspend fun fetchInboxData(): InboxResponseData?
}
