package com.lolaspeak.lolaspeak.modules.sortkindselector

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractor
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenter
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouter
import java.lang.ref.WeakReference

object SortKindSelectorConfigurator {

    fun configure(fragment: SortKindSelectorFragment) {
        val router = SortKindSelectorRouter(WeakReference(fragment))
        val presenter = SortKindSelectorPresenter(WeakReference(fragment))
        val interactor = SortKindSelectorInteractor(
            presenter,
            getSortKindItems(fragment)
        )
        fragment.configure(interactor, router)
    }

    private fun getSortKindItems(fragment: SortKindSelectorFragment): List<SortKindItem> {
        return fragment.arguments?.getParcelableArrayList(SortKindSelectorFragment.SORT_KINDS_PARAM)
            ?: emptyList()
    }
}
