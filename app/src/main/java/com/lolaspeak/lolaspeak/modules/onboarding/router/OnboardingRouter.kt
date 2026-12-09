package com.lolaspeak.lolaspeak.modules.onboarding.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity
import java.lang.ref.WeakReference

class OnboardingRouter(
    private val activity: WeakReference<OnboardingActivity>
) : OnboardingRouterInput {

    override fun openFirstLaunchScreen() {
        val intent = Intent(activity.get(), FirstLaunchActivity::class.java)
        activity.get()?.startActivity(intent)
        activity.get()?.overridePendingTransition(0, 0)
        activity.get()?.finish()
    }
}
