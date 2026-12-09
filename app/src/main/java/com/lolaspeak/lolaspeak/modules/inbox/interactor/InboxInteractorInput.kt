package com.lolaspeak.lolaspeak.modules.inbox.interactor

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem

interface InboxInteractorInput {

    fun close()
    fun initialize()
    fun requestInboxTip(item: InboxItem)
}
