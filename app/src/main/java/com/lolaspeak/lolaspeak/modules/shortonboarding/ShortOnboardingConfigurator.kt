package com.lolaspeak.lolaspeak.modules.shortonboarding

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractor
import com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenter
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouter
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object ShortOnboardingConfigurator {
    fun configure(activity: ShortOnboardingActivity) {
        val shortOnboardingRouter = ShortOnboardingRouter(WeakReference(activity))
        val shortOnboardingPresenter = ShortOnboardingPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ShortOnboardingInteractor(
                shortOnboardingPresenter,
                application.mixpanelAnalytics,
                InternalAnalytics(WeakReference(activity)),
                RemoteConfigService(),
                getIsSubscribed(activity),
                getFreeTrialAvailable(activity),
                getFreeTrialDays(activity)
            ),
            shortOnboardingRouter
        )
    }

    private fun getIsSubscribed(activity: ShortOnboardingActivity): Boolean {
        return activity.intent.getBooleanExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, false)
    }

    private fun getFreeTrialAvailable(activity: ShortOnboardingActivity): Boolean {
        return activity.intent.getBooleanExtra(ShortOnboardingActivity.FREE_TRIAL_AVAILABLE_EXTRA, false)
    }

    private fun getFreeTrialDays(activity: ShortOnboardingActivity): Int {
        return activity.intent.getIntExtra(ShortOnboardingActivity.FREE_TRIAL_DAYS_EXTRA, 0)
    }
}
