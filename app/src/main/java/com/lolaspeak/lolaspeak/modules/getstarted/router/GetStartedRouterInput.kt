package com.lolaspeak.lolaspeak.modules.getstarted.router



interface GetStartedRouterInput {

    fun openLanguagesActivity(): Unit
    fun openShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int): Unit
    fun openUserLoginModal(): Unit
}
