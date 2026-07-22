package com.lolaspeak.lolaspeak.modules.contentfilter.router

import android.app.Activity
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import java.lang.ref.WeakReference

class ContentFilterRouter(
    private val activity: WeakReference<ContentFilterActivity>
) : ContentFilterRouterInput {

    override fun close() {
        activity.get()?.setResult(Activity.RESULT_CANCELED)
        activity.get()?.finish()
    }

    override fun closeWithResult(contentFilter: ContentFilter) {
        activity.get()?.let { contentFilterActivity ->
            val intent = Intent()
            intent.putExtra(ContentFilterActivity.CONTENT_FILTER_RESULT_EXTRA, contentFilter)
            contentFilterActivity.setResult(Activity.RESULT_OK, intent)
        }
        activity.get()?.finish()
    }
}
