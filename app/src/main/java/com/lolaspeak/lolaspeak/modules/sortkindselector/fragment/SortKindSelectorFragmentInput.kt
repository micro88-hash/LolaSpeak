package com.lolaspeak.lolaspeak.modules.sortkindselector.fragment

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem

interface SortKindSelectorFragmentInput {

    fun close(): Unit
    fun displaySortKinds(items: List<SortKindItem>): Unit
    fun displaySortKindResult(kind: SortKind): Unit
}
