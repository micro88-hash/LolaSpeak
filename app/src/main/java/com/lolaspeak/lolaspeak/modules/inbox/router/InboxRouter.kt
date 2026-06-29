package com.lolaspeak.lolaspeak.modules.inbox.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class InboxRouter : InboxRouterInput {
    private var xi: ,
    fun InboxRouter(activity: WeakReference<InboxActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val inboxActivity: InboxActivity = activity.get()
        if (inboxActivity != null) {
        inboxActivity.finish()
    }
    fun openTipsActivity(tipId: Int): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) TipsActivity.class)
        intent.putExtra("TIP_ID_EXTRA", tipId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.INBOX)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.INBOX_VIDEO)
        val inboxActivity: InboxActivity = activity.get()
        if (inboxActivity != null) {
        inboxActivity.startActivity(intent)
    }
}
