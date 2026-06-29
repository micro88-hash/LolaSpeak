package com.lolaspeak.lolaspeak.modules.onboarding

import android.app.Application
import com.lolaspeak.lolaspeak.extensions.ActivityExtKt
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor
import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenter
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouter
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import java.lang.ref.WeakReference
object OnboardingConfigurator {
    private var xi: ,
    private var onboardingRouter: OnboardingRouter
    private var onboardingPresenter: OnboardingPresenter
    private var onboardingActivity: OnboardingActivity
    private var recognizer: Recognizer
    private var internalAnalytics: InternalAnalytics
    private var application: Application
    private var application2: Application
    private var mixpanelAnalytics: MixpanelAnalyticsInput
    private var localStorage: LocalStorageInput
    private var absolutePath: String
    private var onboardingActivity2: OnboardingActivity
}
