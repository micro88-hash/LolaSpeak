package com.lolaspeak.lolaspeak.modules.sortkindselector.router

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class SortKindSelectorRouter : SortKindSelectorRouterInput {
    private var xi: ,
    fun SortKindSelectorRouter(fragment: WeakReference<SortKindSelectorFragment>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val sortKindSelectorFragment: SortKindSelectorFragment = fragment.get()
        if (sortKindSelectorFragment != null) {
        sortKindSelectorFragment.dismiss()
    }
}
