package com.lolaspeak.lolaspeak.modules.inbox.presenter

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem

interface InboxPresenterInput {

    fun close()
    fun hideLoader()
    fun presentInboxItems(items: List<InboxItem>)
    fun presentInboxTip(tipId: Int)
    fun updateInboxItemsAt(index: Int)
}
