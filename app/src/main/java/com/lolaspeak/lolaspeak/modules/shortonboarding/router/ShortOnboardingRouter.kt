package com.lolaspeak.lolaspeak.modules.shortonboarding.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class ShortOnboardingRouter : ShortOnboardingRouterInput {
    private var xi: ,
    fun ShortOnboardingRouter(activity: WeakReference<ShortOnboardingActivity>): public {
        activity = activity
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SHORT_ONBOARDING)
        val shortOnboardingActivity: ShortOnboardingActivity = activity.get()
        if (shortOnboardingActivity != null) {
        shortOnboardingActivity.startActivity(intent)
        val shortOnboardingActivity2: ShortOnboardingActivity = activity.get()
        if (shortOnboardingActivity2 != null) {
        shortOnboardingActivity2.finish()
    }
    fun openLanguagesActivity(): Unit {
        val shortOnboardingActivity: ShortOnboardingActivity = activity.get()
        if (shortOnboardingActivity != null) {
        val intent: Intent = Intent(shortOnboardingActivity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        shortOnboardingActivity.startActivity(intent)
        shortOnboardingActivity.finish()
    }
}
