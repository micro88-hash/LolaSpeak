package com.lolaspeak.lolaspeak.modules.shortonboarding.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.languages.helpers.FirstLaunchLanguage
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import java.lang.ref.WeakReference

class ShortOnboardingRouter(
    private val activity: WeakReference<ShortOnboardingActivity>
) : ShortOnboardingRouterInput {

    override fun openPaywall() {
        markIntroCompleted()
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.SHORT_ONBOARDING)
        activity.get()?.startActivity(intent)
        activity.get()?.finish()
    }

    override fun openFirstLaunchLanguage() {
        val shortOnboardingActivity = activity.get()
        if (shortOnboardingActivity != null) {
            markIntroCompleted()
            FirstLaunchLanguage.applyAndOpenMain(shortOnboardingActivity)
        }
    }

    /**
     * The last intro page was passed: offline the intro (welcome + intro pages) no longer shows at launch
     * (MainInteractor, LocalStorage.introCompleted).
     */
    private fun markIntroCompleted() {
        val context = activity.get() ?: return
        LocalStorage.createInstance(context).introCompleted = true
    }
}
