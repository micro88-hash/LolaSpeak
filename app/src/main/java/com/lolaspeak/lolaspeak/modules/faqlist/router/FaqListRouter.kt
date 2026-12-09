package com.lolaspeak.lolaspeak.modules.faqlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import java.lang.ref.WeakReference

class FaqListRouter(
    private val activity: WeakReference<FaqListActivity>
) : FaqListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openFaqItem(item: FaqItem) {
        val intent = Intent(activity.get(), FaqItemActivity::class.java)
        intent.putExtra(FaqItemActivity.FAQ_ITEM_EXTRA, item)
        activity.get()?.startActivity(intent)
    }
}
