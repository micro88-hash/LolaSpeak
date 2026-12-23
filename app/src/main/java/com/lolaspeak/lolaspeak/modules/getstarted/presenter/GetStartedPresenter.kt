package com.lolaspeak.lolaspeak.modules.getstarted.presenter

import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput
import java.lang.ref.WeakReference

class GetStartedPresenter(
    private val activity: WeakReference<GetStartedActivityInput>
) : GetStartedPresenterInput {

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentFirstLaunchLanguage() {
        activity.get()?.displayFirstLaunchLanguage()
    }

    override fun presentUserLoginModal() {
        activity.get()?.displayUserLoginModal()
    }

    override fun presentShortOnboardingActivity(
        isSubscribed: Boolean,
        freeTrialAvailable: Boolean,
        freeTrialDays: Int
    ) {
        activity.get()?.displayShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays)
    }
}
