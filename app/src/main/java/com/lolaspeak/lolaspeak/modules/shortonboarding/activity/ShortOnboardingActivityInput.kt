package com.lolaspeak.lolaspeak.modules.shortonboarding.activity

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem

interface ShortOnboardingActivityInput {

    fun displayFreeTrialEnabled(index: Int): Unit
    fun displayFirstLaunchLanguage(): Unit
    fun displayPage(index: Int): Unit
    fun displayPages(pages: List<ShortOnboardingPageItem>): Unit
    fun displayPaywall(): Unit
    fun displayWhatYouGetPaging(index: Int): Unit
}
