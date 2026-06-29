package com.lolaspeak.lolaspeak.modules.cancelsubscription.router

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity
import java.lang.ref.WeakReference
class CancelSubscriptionRouter : CancelSubscriptionRouterInput {
    private var xi: ,
    fun CancelSubscriptionRouter(activity: WeakReference<CancelSubscriptionActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val cancelSubscriptionActivity: CancelSubscriptionActivity = activity.get()
        if (cancelSubscriptionActivity != null) {
        cancelSubscriptionActivity.finish()
    }
}
