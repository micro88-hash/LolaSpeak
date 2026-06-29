package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
interface PhrasePackListInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun removeContentFilters(): Unit
    fun requestContentFilterPicker(contentFilterKind: ContentFilterKind): Unit
    fun requestPhrasePack(pack: PhrasePackListItem): Unit
    fun updateContentFilter(contentFilter: ContentFilter): Unit
}
