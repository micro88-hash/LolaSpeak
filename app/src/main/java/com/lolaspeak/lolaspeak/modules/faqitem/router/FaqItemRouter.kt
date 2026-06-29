package com.lolaspeak.lolaspeak.modules.faqitem.router

import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import java.lang.ref.WeakReference
class FaqItemRouter : FaqItemRouterInput {
    private var xi: ,
    fun FaqItemRouter(activity: WeakReference<FaqItemActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val faqItemActivity: FaqItemActivity = activity.get()
        if (faqItemActivity != null) {
        faqItemActivity.finish()
    }
}
