package com.lolaspeak.lolaspeak.modules.sortkindselector

import android.os.Bundle
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractor
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenter
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouter
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
object SortKindSelectorConfigurator {
    private var xi: ,
    fun getSortKindItems(fragment: SortKindSelectorFragment): List<SortKindItem> {
        ArrayList parcelableArrayList
        val arguments: Bundle = fragment.getArguments()
        return (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList(SortKindSelectorFragment.SORT_KINDS_PARAM)) == null) ? emptyList() : parcelableArrayList
    }
}
