package com.lolaspeak.lolaspeak.modules.sortkindselector.fragment

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import java.util.List
interface SortKindSelectorFragmentInput {

    fun close(): Unit
    fun displaySortKindResult(kind: SortKind): Unit
    fun displaySortKinds(items: List<SortKindItem>): Unit
}
