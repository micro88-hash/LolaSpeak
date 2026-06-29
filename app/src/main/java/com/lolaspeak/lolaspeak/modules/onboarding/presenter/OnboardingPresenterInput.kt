package com.lolaspeak.lolaspeak.modules.onboarding.presenter

import android.net.Uri
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import io.sentry.profilemeasurements.ProfileMeasurement
import java.util.List
interface OnboardingPresenterInput {

    fun congratulate(): Unit
    fun hideRewindForwardButton(): Unit
    fun mute(): Unit
    fun presentCurrentProgress(percents: Int): Unit
    fun presentCurrentState(state: PracticeState): Unit
    fun presentFirstLaunchScreen(): Unit
    fun presentPermissionsRequest(): Unit
    fun presentPressToSpeakTooltip(visible: Boolean): Unit
    fun presentRecognitionPhrase(indices: List<WordIndex>): Unit
    fun presentSegmentProgress(percent: Float): Unit
    fun presentSpeakAnimation(active: Boolean): Unit
    fun presentSubtitles(subtitles: Subtitles): Unit
    fun presentVideo(rawId: Int): Unit
    fun presentVideo(uri: Uri): Unit
    fun seekVideoTo(milliseconds: Int): Unit
    fun stop(): Unit
    fun toggleWatchingReviewLabel(visible: Boolean): Unit
    fun unMute(): Unit
}
