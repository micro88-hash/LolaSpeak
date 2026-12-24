package com.lolaspeak.lolaspeak.modules.getstarted.activity

interface GetStartedActivityInput {

    fun displayFirstLaunchLanguage(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int): Unit
    fun displayUserLoginModal(): Unit
}
