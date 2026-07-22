package com.lolaspeak.lolaspeak.modules.contentfilter.presenter

import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivityInput
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import java.lang.ref.WeakReference

class ContentFilterPresenter(
    private val activity: WeakReference<ContentFilterActivityInput>
) : ContentFilterPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun closeWithResult(contentFilter: ContentFilter) {
        activity.get()?.closeWithResult(contentFilter)
    }

    override fun presentContentFilterItems(items: List<ContentFilter>) {
        activity.get()?.displayContentFilterItems(items)
    }
}
