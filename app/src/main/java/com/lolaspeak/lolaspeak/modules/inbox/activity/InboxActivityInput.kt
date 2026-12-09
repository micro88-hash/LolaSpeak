package com.lolaspeak.lolaspeak.modules.inbox.activity

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem

interface InboxActivityInput {

    fun hideLoader()
    fun close()
    fun displayInboxItems(items: List<InboxItem>)
    fun displayInboxTip(tipId: Int)
    fun updateInboxItemsAt(index: Int)
}
