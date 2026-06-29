package com.lolaspeak.lolaspeak.modules.inbox.interactor

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
interface InboxInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestInboxTip(item: InboxItem): Unit
}
