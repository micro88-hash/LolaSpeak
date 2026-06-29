package com.lolaspeak.lolaspeak.modules.sortkindselector.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragmentInput
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
class SortKindSelectorPresenter : SortKindSelectorPresenterInput {
    private var xi: ,
    fun SortKindSelectorPresenter(fragment: WeakReference<SortKindSelectorFragmentInput>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val sortKindSelectorFragmentInput: SortKindSelectorFragmentInput = fragment.get()
        if (sortKindSelectorFragmentInput != null) {
        sortKindSelectorFragmentInput.close()
    }
    fun presentSortKinds(items: List<SortKindItem>): Unit {
        val sortKindSelectorFragmentInput: SortKindSelectorFragmentInput = fragment.get()
        if (sortKindSelectorFragmentInput != null) {
        sortKindSelectorFragmentInput.displaySortKinds(items)
    }
    fun presentSortKindResult(kind: SortKind): Unit {
        val sortKindSelectorFragmentInput: SortKindSelectorFragmentInput = fragment.get()
        if (sortKindSelectorFragmentInput != null) {
        sortKindSelectorFragmentInput.displaySortKindResult(kind)
    }
}
