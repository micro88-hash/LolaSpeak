package com.lolaspeak.lolaspeak.modules.getstarted.presenter

import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput
import java.lang.ref.WeakReference
class GetStartedPresenter : GetStartedPresenterInput {
    private var xi: ,
    fun GetStartedPresenter(activity: WeakReference<GetStartedActivityInput>): public {
        activity = activity
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val getStartedActivityInput: GetStartedActivityInput = activity.get()
        if (getStartedActivityInput != null) {
        getStartedActivityInput.displayLoaderState(visible)
    }
    fun presentLanguagesActivity(): Unit {
        val getStartedActivityInput: GetStartedActivityInput = activity.get()
        if (getStartedActivityInput != null) {
        getStartedActivityInput.displayLanguagesActivity()
    }
    fun presentUserLoginModal(): Unit {
        val getStartedActivityInput: GetStartedActivityInput = activity.get()
        if (getStartedActivityInput != null) {
        getStartedActivityInput.displayUserLoginModal()
    }
    fun presentShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int): Unit {
        val getStartedActivityInput: GetStartedActivityInput = activity.get()
        if (getStartedActivityInput != null) {
        getStartedActivityInput.displayShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays)
    }
}
