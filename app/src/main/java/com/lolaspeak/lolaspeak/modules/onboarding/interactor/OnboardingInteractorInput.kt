package com.lolaspeak.lolaspeak.modules.onboarding.interactor

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
interface OnboardingInteractorInput {

    fun destroyServices(): Unit
    fun initialize(): Unit
    fun notifySeekingCompleted(): Unit
    fun requestClose(): Unit
    fun requestPause(): Unit
    fun requestPlay(): Unit
    fun requestRecognition(): Unit
    fun requestRewindForward(): Unit
    fun requestRewindSegmentToStart(): Unit
    fun setActivityPaused(): Unit
    fun setActivityResume(): Unit
    fun setActivityStop(): Unit
    fun setVideoCompleted(): Unit
    fun setVideoProgress(milliseconds: Int, duration: Int): Unit
    fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult): Unit
}
