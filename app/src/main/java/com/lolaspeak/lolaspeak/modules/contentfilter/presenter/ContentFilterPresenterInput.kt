package com.lolaspeak.lolaspeak.modules.contentfilter.presenter

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import java.util.List
interface ContentFilterPresenterInput {

    fun close(): Unit
    fun closeWithResult(contentFilter: ContentFilter): Unit
    fun presentContentFilterItems(items: List<ContentFilter>): Unit
}
