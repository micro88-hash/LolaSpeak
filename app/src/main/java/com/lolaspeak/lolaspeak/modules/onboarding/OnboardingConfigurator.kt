package com.lolaspeak.lolaspeak.modules.onboarding

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.extensions.getOutputDirectory
import com.lolaspeak.lolaspeak.services.jsonassets.JsonAssets
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor
import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenter
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouter
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import java.lang.ref.WeakReference

object OnboardingConfigurator {

    fun configure(activity: OnboardingActivity) {
        val onboardingRouter = OnboardingRouter(WeakReference(activity))
        val onboardingPresenter = OnboardingPresenter(WeakReference(activity))
        val recognizer = Recognizer(activity, true)
        val internalAnalytics = InternalAnalytics(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            OnboardingInteractor(
                onboardingPresenter,
                recognizer,
                internalAnalytics,
                application.mixpanelAnalytics,
                application.localStorage,
                activity.getOutputDirectory()!!.absolutePath,
                JsonAssets.getBlocking(activity, "onboarding_intro.json"),
                JsonAssets.getBlocking(activity, "onboarding_review.json"),
                activity.getVideoFilePath(Onboarding.REVIEW.fileName)
            ),
            onboardingRouter
        )
    }
}
