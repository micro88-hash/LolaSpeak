package com.lolaspeak.lolaspeak.modules.sortkindselector.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragmentInput
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import java.lang.ref.WeakReference

class SortKindSelectorPresenter(
    private val fragment: WeakReference<SortKindSelectorFragmentInput>
) : SortKindSelectorPresenterInput {

    override fun close() {
        fragment.get()?.close()
    }

    override fun presentSortKinds(items: List<SortKindItem>) {
        fragment.get()?.displaySortKinds(items)
    }

    override fun presentSortKindResult(kind: SortKind) {
        fragment.get()?.displaySortKindResult(kind)
    }
}
