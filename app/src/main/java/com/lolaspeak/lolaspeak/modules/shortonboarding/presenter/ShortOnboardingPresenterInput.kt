package com.lolaspeak.lolaspeak.modules.shortonboarding.presenter

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import java.util.List
interface ShortOnboardingPresenterInput {

    fun displayPages(pages: List<ShortOnboardingPageItem>): Unit
    fun presentFreeTrialEnabled(index: Int): Unit
    fun presentLanguagesActivity(): Unit
    fun presentPage(index: Int): Unit
    fun presentPaywall(): Unit
    fun presentWhatYouGetPaging(index: Int): Unit
}
