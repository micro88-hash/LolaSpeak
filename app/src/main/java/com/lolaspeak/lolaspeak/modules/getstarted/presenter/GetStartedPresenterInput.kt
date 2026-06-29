package com.lolaspeak.lolaspeak.modules.getstarted.presenter



interface GetStartedPresenterInput {

    fun presentLanguagesActivity(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int): Unit
    fun presentUserLoginModal(): Unit
}
