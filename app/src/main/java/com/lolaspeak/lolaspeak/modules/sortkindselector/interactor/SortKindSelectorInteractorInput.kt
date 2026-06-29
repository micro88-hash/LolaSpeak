package com.lolaspeak.lolaspeak.modules.sortkindselector.interactor

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
interface SortKindSelectorInteractorInput {

    fun initialize(): Unit
    fun selectSortKind(kind: SortKind): Unit
}
