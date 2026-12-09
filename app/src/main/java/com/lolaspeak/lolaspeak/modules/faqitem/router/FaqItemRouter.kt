package com.lolaspeak.lolaspeak.modules.faqitem.router

import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import java.lang.ref.WeakReference

class FaqItemRouter(
    private val activity: WeakReference<FaqItemActivity>
) : FaqItemRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
