package com.lolaspeak.lolaspeak.modules.giftactivation.router

import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import java.lang.ref.WeakReference

class GiftActivationRouter(
    private val activity: WeakReference<GiftActivationActivity>
) : GiftActivationRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openMainActivity() {
        val giftActivationActivity = activity.get() ?: return
        giftActivationActivity.finishAffinity()
        try {
            val packageManager = giftActivationActivity.packageManager
            val launchIntent = packageManager?.getLaunchIntentForPackage(giftActivationActivity.packageName)
            if (launchIntent != null) {
                giftActivationActivity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
    }
}
