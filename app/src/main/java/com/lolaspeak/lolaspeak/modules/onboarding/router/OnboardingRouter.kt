package com.lolaspeak.lolaspeak.modules.onboarding.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity
import java.lang.ref.WeakReference
class OnboardingRouter : OnboardingRouterInput {
    private var xi: ,
    fun OnboardingRouter(activity: WeakReference<OnboardingActivity>): public {
        activity = activity
    }
    fun openFirstLaunchScreen(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) FirstLaunchActivity.class)
        val onboardingActivity: OnboardingActivity = activity.get()
        if (onboardingActivity != null) {
        onboardingActivity.startActivity(intent)
        val onboardingActivity2: OnboardingActivity = activity.get()
        if (onboardingActivity2 != null) {
        onboardingActivity2.overridePendingTransition(0, 0)
        val onboardingActivity3: OnboardingActivity = activity.get()
        if (onboardingActivity3 != null) {
        onboardingActivity3.finish()
    }
}
