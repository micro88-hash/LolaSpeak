package com.lolaspeak.lolaspeak.modules.getstarted.interactor



interface GetStartedInteractorInput {

    fun initialize(): Unit
    fun onVideoIsPlaying(): Unit
    fun requestOnboardingStart(): Unit
    fun requestUserLoginModal(): Unit
    fun trackCloseClicked(): Unit
    fun trackGetStartedClicked(): Unit
}
