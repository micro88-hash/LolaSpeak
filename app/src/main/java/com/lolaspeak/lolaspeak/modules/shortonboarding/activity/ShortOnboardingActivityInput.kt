package com.lolaspeak.lolaspeak.modules.shortonboarding.activity

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import java.util.List
interface ShortOnboardingActivityInput {

    fun displayFreeTrialEnabled(index: Int): Unit
    fun displayLanguagesActivity(): Unit
    fun displayPage(index: Int): Unit
    fun displayPages(pages: List<ShortOnboardingPageItem>): Unit
    fun displayPaywall(): Unit
    fun displayWhatYouGetPaging(index: Int): Unit
}
