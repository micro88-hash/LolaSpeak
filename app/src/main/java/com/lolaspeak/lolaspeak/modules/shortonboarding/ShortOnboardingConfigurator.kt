package com.lolaspeak.lolaspeak.modules.shortonboarding

import android.app.Application
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractor
import com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenter
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouter
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference
object ShortOnboardingConfigurator {
    private var xi: ,
    private var shortOnboardingRouter: ShortOnboardingRouter
    private var shortOnboardingPresenter: ShortOnboardingPresenter
    private var application: Application
    fun getIsSubscribed(activity: ShortOnboardingActivity): Boolean {
        return activity.getIntent().getBooleanExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, false)
    }
    fun getFreeTrialAvailable(activity: ShortOnboardingActivity): Boolean {
        return activity.getIntent().getBooleanExtra(ShortOnboardingActivity.FREE_TRIAL_AVAILABLE_EXTRA, false)
    }
    fun getFreeTrialDays(activity: ShortOnboardingActivity): Int {
        return activity.getIntent().getIntExtra(ShortOnboardingActivity.FREE_TRIAL_DAYS_EXTRA, 0)
    }
}
