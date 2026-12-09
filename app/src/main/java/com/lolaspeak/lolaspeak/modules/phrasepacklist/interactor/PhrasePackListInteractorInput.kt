package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem

interface PhrasePackListInteractorInput {
    fun onResume()
    fun requestPhrasePack(pack: PhrasePackListItem)
    fun close()
    fun requestContentFilterPicker(contentFilterKind: ContentFilterKind)
    fun updateContentFilter(contentFilter: ContentFilter)
    fun removeContentFilters()
}
