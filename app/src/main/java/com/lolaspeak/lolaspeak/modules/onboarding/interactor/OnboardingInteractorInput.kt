package com.lolaspeak.lolaspeak.modules.onboarding.interactor

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult

interface OnboardingInteractorInput {

    fun initialize(): Unit
    fun setVideoProgress(milliseconds: Int, duration: Int): Unit
    fun requestPause(): Unit
    fun requestPlay(): Unit
    fun destroyServices(): Unit
    fun setActivityPaused(): Unit
    fun setActivityResume(): Unit
    fun setActivityStop(): Unit
    fun requestRecognition(): Unit
    fun requestRewindSegmentToStart(): Unit
    fun requestClose(): Unit
    fun setVideoCompleted(): Unit
    fun notifySeekingCompleted(): Unit
    fun requestRewindForward(): Unit
    fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult): Unit
}
