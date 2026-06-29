package com.lolaspeak.lolaspeak.modules.contentfilter.presenter

import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivityInput
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import java.lang.ref.WeakReference
import java.util.List
class ContentFilterPresenter : ContentFilterPresenterInput {
    private var xi: ,
    fun ContentFilterPresenter(activity: WeakReference<ContentFilterActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val contentFilterActivityInput: ContentFilterActivityInput = activity.get()
        if (contentFilterActivityInput != null) {
        contentFilterActivityInput.close()
    }
    fun closeWithResult(contentFilter: ContentFilter): Unit {
        val contentFilterActivityInput: ContentFilterActivityInput = activity.get()
        if (contentFilterActivityInput != null) {
        contentFilterActivityInput.closeWithResult(contentFilter)
    }
    fun presentContentFilterItems(items: List<ContentFilter>): Unit {
        val contentFilterActivityInput: ContentFilterActivityInput = activity.get()
        if (contentFilterActivityInput != null) {
        contentFilterActivityInput.displayContentFilterItems(items)
    }
}
