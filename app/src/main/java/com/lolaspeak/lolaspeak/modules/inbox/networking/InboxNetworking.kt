package com.lolaspeak.lolaspeak.modules.inbox.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData

class InboxNetworking(
    private val apiService: BackendService
) : InboxNetworkingInput {

    override suspend fun fetchInboxData(): InboxResponseData? {
        return try {
            apiService.getInbox()
        } catch (e: Exception) {
            null
        }
    }
}
