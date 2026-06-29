package com.lolaspeak.lolaspeak.modules.faqlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import java.lang.ref.WeakReference
class FaqListRouter : FaqListRouterInput {
    private var xi: ,
    fun FaqListRouter(activity: WeakReference<FaqListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val faqListActivity: FaqListActivity = activity.get()
        if (faqListActivity != null) {
        faqListActivity.finish()
    }
    fun openFaqItem(item: FaqItem): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) FaqItemActivity.class)
        intent.putExtra(FaqItemActivity.FAQ_ITEM_EXTRA, item)
        val faqListActivity: FaqListActivity = activity.get()
        if (faqListActivity != null) {
        faqListActivity.startActivity(intent)
    }
}
