package com.lolaspeak.lolaspeak.modules.onboarding.activity

import android.net.Uri
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import io.sentry.profilemeasurements.ProfileMeasurement
import java.util.List
interface OnboardingActivityInput {

    fun congratulate(): Unit
    fun displayCurrentProgress(percents: Int): Unit
    fun displayCurrentState(state: PracticeState): Unit
    fun displayFirstLaunchScreen(): Unit
    fun displayPermissionsRequest(): Unit
    fun displayPressToSpeakTooltip(visible: Boolean): Unit
    fun displayRecognitionPhrase(indices: List<WordIndex>): Unit
    fun displaySegmentProgress(percent: Float): Unit
    fun displaySpeakAnimation(active: Boolean): Unit
    fun displaySubtitles(subtitles: Subtitles): Unit
    fun displayVideo(rawId: Int): Unit
    fun displayVideo(uri: Uri): Unit
    fun hideRewindForwardButton(): Unit
    fun mute(): Unit
    fun seekVideoTo(milliseconds: Int): Unit
    fun stop(): Unit
    fun toggleWatchingReviewLabel(visible: Boolean): Unit
    fun unMute(): Unit
}
