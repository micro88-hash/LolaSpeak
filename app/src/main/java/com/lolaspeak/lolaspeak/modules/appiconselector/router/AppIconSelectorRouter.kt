package com.lolaspeak.lolaspeak.modules.appiconselector.router

import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import java.lang.ref.WeakReference

class AppIconSelectorRouter(
    private val fragment: WeakReference<AppIconSelectorFragment>
) : AppIconSelectorRouterInput {

    override fun close() {
        fragment.get()?.dismiss()
    }
}
