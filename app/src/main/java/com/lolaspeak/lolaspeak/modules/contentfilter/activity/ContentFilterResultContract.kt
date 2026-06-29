package com.lolaspeak.lolaspeak.modules.contentfilter.activity

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
class ContentFilterResultContract : ActivityResultContract<ContentFilterRequest, ContentFilter> {
    private var xi: ,
    private var intent: Intent
    private var intent: return
    fun parseResult(resultCode: Int, intent: Intent): ContentFilter {
        if (resultCode != -1 || intent == null) {
        return null
        return (ContentFilter) intent.getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_RESULT_EXTRA)
    }
}
