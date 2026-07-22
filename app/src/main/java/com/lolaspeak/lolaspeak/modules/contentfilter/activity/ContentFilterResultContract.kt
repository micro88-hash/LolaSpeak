package com.lolaspeak.lolaspeak.modules.contentfilter.activity

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest

class ContentFilterResultContract :
    ActivityResultContract<ContentFilterRequest, ContentFilter?>() {

    override fun createIntent(context: Context, input: ContentFilterRequest): Intent {
        val intent = Intent(context, ContentFilterActivity::class.java)
        intent.putExtra(ContentFilterActivity.CONTENT_FILTER_REQUEST_EXTRA, input)
        return intent
    }

    override fun parseResult(resultCode: Int, intent: Intent?): ContentFilter? {
        if (resultCode == Activity.RESULT_OK && intent != null) {
            return intent.getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_RESULT_EXTRA)
        }
        return null
    }
}
