package com.lolaspeak.lolaspeak.modules.contentfilter.router

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
interface ContentFilterRouterInput {

    fun close(): Unit
    fun closeWithResult(contentFilter: ContentFilter): Unit
}
