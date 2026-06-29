package com.lolaspeak.lolaspeak.modules.inbox.presenter

import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import java.lang.ref.WeakReference
import java.util.List
class InboxPresenter : InboxPresenterInput {
    private var xi: ,
    fun InboxPresenter(activity: WeakReference<InboxActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val inboxActivityInput: InboxActivityInput = activity.get()
        if (inboxActivityInput != null) {
        inboxActivityInput.close()
    }
    fun hideLoader(): Unit {
        val inboxActivityInput: InboxActivityInput = activity.get()
        if (inboxActivityInput != null) {
        inboxActivityInput.hideLoader()
    }
    fun presentInboxItems(items: List<InboxItem>): Unit {
        val inboxActivityInput: InboxActivityInput = activity.get()
        if (inboxActivityInput != null) {
        inboxActivityInput.displayInboxItems(items)
    }
    fun presentInboxTip(tipId: Int): Unit {
        val inboxActivityInput: InboxActivityInput = activity.get()
        if (inboxActivityInput != null) {
        inboxActivityInput.displayInboxTip(tipId)
    }
    fun updateInboxItemsAt(index: Int): Unit {
        val inboxActivityInput: InboxActivityInput = activity.get()
        if (inboxActivityInput != null) {
        inboxActivityInput.updateInboxItemsAt(index)
    }
}
