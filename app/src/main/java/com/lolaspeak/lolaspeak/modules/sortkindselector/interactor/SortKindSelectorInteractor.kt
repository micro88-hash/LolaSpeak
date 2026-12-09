package com.lolaspeak.lolaspeak.modules.sortkindselector.interactor

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenterInput

class SortKindSelectorInteractor(
    private val presenter: SortKindSelectorPresenterInput,
    private val items: List<SortKindItem>
) : SortKindSelectorInteractorInput {

    override fun initialize() {
        if (items.isNotEmpty()) {
            presenter.presentSortKinds(items)
        } else {
            presenter.close()
        }
    }

    override fun selectSortKind(kind: SortKind) {
        presenter.presentSortKindResult(kind)
        presenter.close()
    }
}
