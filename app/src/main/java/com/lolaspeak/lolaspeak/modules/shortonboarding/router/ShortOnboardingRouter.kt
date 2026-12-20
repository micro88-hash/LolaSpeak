package com.lolaspeak.lolaspeak.modules.shortonboarding.router

import com.lolaspeak.lolaspeak.modules.quizintro.QuizIntroActivity
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class ShortOnboardingRouter(
    private val activity: WeakReference<ShortOnboardingActivity>
) : ShortOnboardingRouterInput {

    // After the intro screens comes the "Test Your English (Quiz)" screen; it continues to the paywall /
    // language selection itself (QuizIntroActivity.continueFlow).
    override fun openPaywall() {
        val shortOnboardingActivity = activity.get() ?: return
        shortOnboardingActivity.startActivity(QuizIntroActivity.intent(shortOnboardingActivity, QuizIntroActivity.NEXT_PAYWALL))
        shortOnboardingActivity.finish()
    }

    override fun openLanguagesActivity() {
        val shortOnboardingActivity = activity.get()
        if (shortOnboardingActivity != null) {
            shortOnboardingActivity.startActivity(QuizIntroActivity.intent(shortOnboardingActivity, QuizIntroActivity.NEXT_LANGUAGES))
            shortOnboardingActivity.finish()
        }
    }
}
