package com.lolaspeak.lolaspeak.modules.inbox.activity

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import java.util.List
interface InboxActivityInput {

    fun close(): Unit
    fun displayInboxItems(items: List<InboxItem>): Unit
    fun displayInboxTip(tipId: Int): Unit
    fun hideLoader(): Unit
    fun updateInboxItemsAt(index: Int): Unit
}
