package com.lolaspeak.lolaspeak.modules.shortonboarding.presenter

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem

interface ShortOnboardingPresenterInput {

    fun displayPages(pages: List<ShortOnboardingPageItem>): Unit
    fun presentFreeTrialEnabled(index: Int): Unit
    fun presentFirstLaunchLanguage(): Unit
    fun presentPage(index: Int): Unit
    fun presentPaywall(): Unit
    fun presentWhatYouGetPaging(index: Int): Unit
}
