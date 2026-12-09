package com.lolaspeak.lolaspeak.modules.sortkindselector.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem

interface SortKindSelectorPresenterInput {

    fun close(): Unit
    fun presentSortKinds(items: List<SortKindItem>): Unit
    fun presentSortKindResult(kind: SortKind): Unit
}
