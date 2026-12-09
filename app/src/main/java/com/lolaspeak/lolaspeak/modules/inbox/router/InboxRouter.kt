package com.lolaspeak.lolaspeak.modules.inbox.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class InboxRouter(
    private val activity: WeakReference<InboxActivity>
) : InboxRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openTipsActivity(tipId: Int) {
        val intent = Intent(activity.get(), TipsActivity::class.java)
        intent.putExtra(TipsActivity.TIP_ID_EXTRA, tipId)
        intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.INBOX)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.INBOX_VIDEO)
        activity.get()?.startActivity(intent)
    }
}
