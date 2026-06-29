package com.lolaspeak.lolaspeak.modules.inbox.presenter

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import java.util.List
interface InboxPresenterInput {

    fun close(): Unit
    fun hideLoader(): Unit
    fun presentInboxItems(items: List<InboxItem>): Unit
    fun presentInboxTip(tipId: Int): Unit
    fun updateInboxItemsAt(index: Int): Unit
}
