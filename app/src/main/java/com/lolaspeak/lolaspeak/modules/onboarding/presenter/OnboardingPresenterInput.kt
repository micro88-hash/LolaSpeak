package com.lolaspeak.lolaspeak.modules.onboarding.presenter

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface OnboardingPresenterInput {
    fun presentVideo(name: String)
    fun presentVideo(uri: Uri)
    fun presentCurrentProgress(percents: Int)
    fun presentSubtitles(subtitles: Subtitles)
    fun presentCurrentState(state: PracticeState)
    fun presentSegmentProgress(percent: Float)
    fun seekVideoTo(milliseconds: Int)
    fun presentRecognitionPhrase(indices: List<WordIndex>)
    fun presentSpeakAnimation(active: Boolean)
    fun stop()
    fun mute()
    fun unMute()
    fun toggleWatchingReviewLabel(visible: Boolean)
    fun congratulate()
    fun hideRewindForwardButton()
    fun presentFirstLaunchScreen()
    fun presentPermissionsRequest()
    fun presentPressToSpeakTooltip(visible: Boolean)
}
