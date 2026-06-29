package com.lolaspeak.lolaspeak.modules.sortkindselector.interactor

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenterInput
import java.util.List
class SortKindSelectorInteractor : SortKindSelectorInteractorInput {
    private var xi: ,
    private val presenter: SortKindSelectorPresenterInput
    fun SortKindSelectorInteractor(presenter: SortKindSelectorPresenterInput, items: List<SortKindItem>): public {
        presenter = presenter
        items = items
    }
    fun initialize(): Unit {
        if (!items.isEmpty()) {
        presenter.presentSortKinds(items)
        } else {
        presenter.close()
    }
    fun selectSortKind(kind: SortKind): Unit {
        presenter.presentSortKindResult(kind)
        presenter.close()
    }
}
