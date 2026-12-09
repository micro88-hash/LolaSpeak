package com.lolaspeak.lolaspeak.modules.cancelsubscription.router

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity
import java.lang.ref.WeakReference

class CancelSubscriptionRouter(
    private val activity: WeakReference<CancelSubscriptionActivity>
) : CancelSubscriptionRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
