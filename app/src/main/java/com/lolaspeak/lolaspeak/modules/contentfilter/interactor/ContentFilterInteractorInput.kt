package com.lolaspeak.lolaspeak.modules.contentfilter.interactor

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
interface ContentFilterInteractorInput {

    fun close(): Unit
    fun contentFilterSelected(contentFilter: ContentFilter): Unit
    fun initialize(): Unit
}
