package com.lolaspeak.lolaspeak.modules.sortkindselector.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import java.util.List
interface SortKindSelectorPresenterInput {

    fun close(): Unit
    fun presentSortKindResult(kind: SortKind): Unit
    fun presentSortKinds(items: List<SortKindItem>): Unit
}
