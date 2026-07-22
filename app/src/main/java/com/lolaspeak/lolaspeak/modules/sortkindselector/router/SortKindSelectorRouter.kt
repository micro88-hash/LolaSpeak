package com.lolaspeak.lolaspeak.modules.sortkindselector.router

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import java.lang.ref.WeakReference

class SortKindSelectorRouter(
    private val fragment: WeakReference<SortKindSelectorFragment>
) : SortKindSelectorRouterInput {

    override fun close() {
        fragment.get()?.dismiss()
    }
}
