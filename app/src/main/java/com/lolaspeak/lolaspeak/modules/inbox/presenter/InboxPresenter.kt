package com.lolaspeak.lolaspeak.modules.inbox.presenter

import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import java.lang.ref.WeakReference

class InboxPresenter(
    private val activity: WeakReference<InboxActivityInput>
) : InboxPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun hideLoader() {
        activity.get()?.hideLoader()
    }

    override fun presentInboxItems(items: List<InboxItem>) {
        activity.get()?.displayInboxItems(items)
    }

    override fun presentInboxTip(tipId: Int) {
        activity.get()?.displayInboxTip(tipId)
    }

    override fun updateInboxItemsAt(index: Int) {
        activity.get()?.updateInboxItemsAt(index)
    }
}
