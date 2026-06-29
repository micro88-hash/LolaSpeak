package com.lolaspeak.lolaspeak.modules.onboarding.presenter

import android.net.Uri
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import io.sentry.profilemeasurements.ProfileMeasurement
import java.lang.ref.WeakReference
import java.util.List
class OnboardingPresenter : OnboardingPresenterInput {
    private var k: ,
    fun OnboardingPresenter(activity: WeakReference<OnboardingActivityInput>): public {
        activity = activity
    }
    fun presentVideo(rawId: Int): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayVideo(rawId)
    }
    fun presentVideo(uri: Uri): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayVideo(uri)
    }
    fun presentCurrentProgress(percents: Int): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayCurrentProgress(percents)
    }
    fun presentSubtitles(subtitles: Subtitles): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displaySubtitles(subtitles)
    }
    fun presentCurrentState(state: PracticeState): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayCurrentState(state)
    }
    fun presentSegmentProgress(percent: Float): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displaySegmentProgress(percent)
    }
    fun seekVideoTo(milliseconds: Int): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.seekVideoTo(milliseconds)
    }
    fun presentRecognitionPhrase(indices: List<WordIndex>): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayRecognitionPhrase(indices)
    }
    fun presentSpeakAnimation(active: Boolean): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displaySpeakAnimation(active)
    }
    fun stop(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.stop()
    }
    fun mute(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.mute()
    }
    fun unMute(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.unMute()
    }
    fun toggleWatchingReviewLabel(visible: Boolean): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.toggleWatchingReviewLabel(visible)
    }
    fun congratulate(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.congratulate()
    }
    fun hideRewindForwardButton(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.hideRewindForwardButton()
    }
    fun presentFirstLaunchScreen(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayFirstLaunchScreen()
    }
    fun presentPermissionsRequest(): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayPermissionsRequest()
    }
    fun presentPressToSpeakTooltip(visible: Boolean): Unit {
        val onboardingActivityInput: OnboardingActivityInput = activity.get()
        if (onboardingActivityInput != null) {
        onboardingActivityInput.displayPressToSpeakTooltip(visible)
    }
}
