package com.lolaspeak.lolaspeak.modules.appiconselector.router

import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class AppIconSelectorRouter : AppIconSelectorRouterInput {
    private var xi: ,
    fun AppIconSelectorRouter(fragment: WeakReference<AppIconSelectorFragment>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val appIconSelectorFragment: AppIconSelectorFragment = fragment.get()
        if (appIconSelectorFragment != null) {
        appIconSelectorFragment.dismiss()
    }
}
