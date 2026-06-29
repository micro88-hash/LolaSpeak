package com.lolaspeak.lolaspeak.modules.contentfilter.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import java.lang.ref.WeakReference
import kotlin.Unit
class ContentFilterRouter : ContentFilterRouterInput {
    private var xi: ,
    fun ContentFilterRouter(activity: WeakReference<ContentFilterActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val contentFilterActivity: ContentFilterActivity = activity.get()
        if (contentFilterActivity != null) {
        contentFilterActivity.setResult(0)
        val contentFilterActivity2: ContentFilterActivity = activity.get()
        if (contentFilterActivity2 != null) {
        contentFilterActivity2.finish()
    }
    fun closeWithResult(contentFilter: ContentFilter): Unit {
        val contentFilterActivity: ContentFilterActivity = activity.get()
        if (contentFilterActivity != null) {
        val intent: Intent = Intent()
        intent.putExtra(ContentFilterActivity.CONTENT_FILTER_RESULT_EXTRA, contentFilter)
        val unit: Unit = Unit
        contentFilterActivity.setResult(-1, intent)
        val contentFilterActivity2: ContentFilterActivity = activity.get()
        if (contentFilterActivity2 != null) {
        contentFilterActivity2.finish()
    }
}
