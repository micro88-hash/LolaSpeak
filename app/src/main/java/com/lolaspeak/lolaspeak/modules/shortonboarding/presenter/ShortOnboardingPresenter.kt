package com.lolaspeak.lolaspeak.modules.shortonboarding.presenter

import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import java.lang.ref.WeakReference

class ShortOnboardingPresenter(
    private val activity: WeakReference<ShortOnboardingActivityInput>
) : ShortOnboardingPresenterInput {

    override fun displayPages(pages: List<ShortOnboardingPageItem>) {
        activity.get()?.displayPages(pages)
    }

    override fun presentPage(index: Int) {
        activity.get()?.displayPage(index)
    }

    override fun presentWhatYouGetPaging(index: Int) {
        activity.get()?.displayWhatYouGetPaging(index)
    }

    override fun presentFreeTrialEnabled(index: Int) {
        activity.get()?.displayFreeTrialEnabled(index)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentFirstLaunchLanguage() {
        activity.get()?.displayFirstLaunchLanguage()
    }
}
