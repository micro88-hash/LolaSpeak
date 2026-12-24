package com.lolaspeak.lolaspeak.modules.onboarding.activity

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface OnboardingActivityInput {
    fun displayVideo(name: String)
    fun displayVideo(uri: Uri)
    fun displayCurrentProgress(percents: Int)
    fun displaySubtitles(subtitles: SubtitlesService.Subtitles)
    fun displayCurrentState(state: PracticeState)
    fun displaySegmentProgress(percent: Float)
    fun seekVideoTo(milliseconds: Int)
    fun displayRecognitionPhrase(indices: List<WordIndex>)
    fun displaySpeakAnimation(active: Boolean)
    fun mute()
    fun unMute()
    fun stop()
    fun toggleWatchingReviewLabel(visible: Boolean)
    fun congratulate()
    fun hideRewindForwardButton()
    fun displayFirstLaunchScreen()
    fun displayPermissionsRequest()
    fun displayPressToSpeakTooltip(visible: Boolean)
}
