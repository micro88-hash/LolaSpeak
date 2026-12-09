package com.lolaspeak.lolaspeak.modules.userloginmodal.router

import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment
import java.lang.ref.WeakReference

class UserLoginModalRouter(
    private val fragment: WeakReference<UserLoginModalFragment>
) : UserLoginModalRouterInput {

    override fun close() {
        fragment.get()?.dismiss()
    }

    override fun openMainActivity() {
        val userLoginModalFragment = fragment.get() ?: return
        val activity = userLoginModalFragment.activity ?: return
        activity.finishAffinity()
        try {
            val launchIntent = activity.packageManager?.getLaunchIntentForPackage(activity.packageName)
            if (launchIntent != null) {
                activity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
    }
}
