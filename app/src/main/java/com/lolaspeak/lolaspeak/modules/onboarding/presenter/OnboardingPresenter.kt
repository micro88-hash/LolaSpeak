package com.lolaspeak.lolaspeak.modules.onboarding.presenter

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class OnboardingPresenter(
    private val activity: WeakReference<OnboardingActivityInput>
) : OnboardingPresenterInput {

    override fun presentVideo(name: String) {
        activity.get()?.displayVideo(name)
    }

    override fun presentVideo(uri: Uri) {
        activity.get()?.displayVideo(uri)
    }

    override fun presentCurrentProgress(percents: Int) {
        activity.get()?.displayCurrentProgress(percents)
    }

    override fun presentSubtitles(subtitles: Subtitles) {
        activity.get()?.displaySubtitles(subtitles)
    }

    override fun presentCurrentState(state: PracticeState) {
        activity.get()?.displayCurrentState(state)
    }

    override fun presentSegmentProgress(percent: Float) {
        activity.get()?.displaySegmentProgress(percent)
    }

    override fun seekVideoTo(milliseconds: Int) {
        activity.get()?.seekVideoTo(milliseconds)
    }

    override fun presentRecognitionPhrase(indices: List<WordIndex>) {
        activity.get()?.displayRecognitionPhrase(indices)
    }

    override fun presentSpeakAnimation(active: Boolean) {
        activity.get()?.displaySpeakAnimation(active)
    }

    override fun stop() {
        activity.get()?.stop()
    }

    override fun mute() {
        activity.get()?.mute()
    }

    override fun unMute() {
        activity.get()?.unMute()
    }

    override fun toggleWatchingReviewLabel(visible: Boolean) {
        activity.get()?.toggleWatchingReviewLabel(visible)
    }

    override fun congratulate() {
        activity.get()?.congratulate()
    }

    override fun hideRewindForwardButton() {
        activity.get()?.hideRewindForwardButton()
    }

    override fun presentFirstLaunchScreen() {
        activity.get()?.displayFirstLaunchScreen()
    }

    override fun presentPermissionsRequest() {
        activity.get()?.displayPermissionsRequest()
    }

    override fun presentPressToSpeakTooltip(visible: Boolean) {
        activity.get()?.displayPressToSpeakTooltip(visible)
    }
}
