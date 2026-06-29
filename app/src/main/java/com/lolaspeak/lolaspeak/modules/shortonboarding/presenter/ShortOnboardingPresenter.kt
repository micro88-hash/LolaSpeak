package com.lolaspeak.lolaspeak.modules.shortonboarding.presenter

import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import java.lang.ref.WeakReference
import java.util.List
class ShortOnboardingPresenter : ShortOnboardingPresenterInput {
    private var xi: ,
    fun ShortOnboardingPresenter(activity: WeakReference<ShortOnboardingActivityInput>): public {
        activity = activity
    }
    fun displayPages(pages: List<ShortOnboardingPageItem>): Unit {
        val shortOnboardingActivityInput: ShortOnboardingActivityInput = activity.get()
        if (shortOnboardingActivityInput != null) {
        shortOnboardingActivityInput.displayPages(pages)
    }
    fun presentPage(index: Int): Unit {
        val shortOnboardingActivityInput: ShortOnboardingActivityInput = activity.get()
        if (shortOnboardingActivityInput != null) {
        shortOnboardingActivityInput.displayPage(index)
    }
    fun presentWhatYouGetPaging(index: Int): Unit {
        val shortOnboardingActivityInput: ShortOnboardingActivityInput = activity.get()
        if (shortOnboardingActivityInput != null) {
        shortOnboardingActivityInput.displayWhatYouGetPaging(index)
    }
    fun presentFreeTrialEnabled(index: Int): Unit {
        val shortOnboardingActivityInput: ShortOnboardingActivityInput = activity.get()
        if (shortOnboardingActivityInput != null) {
        shortOnboardingActivityInput.displayFreeTrialEnabled(index)
    }
    fun presentPaywall(): Unit {
        val shortOnboardingActivityInput: ShortOnboardingActivityInput = activity.get()
        if (shortOnboardingActivityInput != null) {
        shortOnboardingActivityInput.displayPaywall()
    }
    fun presentLanguagesActivity(): Unit {
        val shortOnboardingActivityInput: ShortOnboardingActivityInput = activity.get()
        if (shortOnboardingActivityInput != null) {
        shortOnboardingActivityInput.displayLanguagesActivity()
    }
}
