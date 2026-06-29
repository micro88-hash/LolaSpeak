package com.lolaspeak.lolaspeak.modules.review.activity

import android.net.Uri
import android.text.Spannable
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.google.firebase.messaging.Constants
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
interface ReviewActivityInput {

    fun close(): Unit
    fun displayIssueReportModal(episodeId: Int): Unit
    fun displayLoadingProgress(progress: Int, label: String, description: String): Unit
    fun displayProgress(progress: Int): Unit
    fun displayRecognitionPhrase(spannable: Spannable): Unit
    fun displaySettingMenu(active: Boolean, translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean): Unit
    fun displaySubtitles(subtitles: Subtitles): Unit
    fun displayVideo(uri: Uri, isNative: Boolean): Unit
    fun pause(): Unit
    fun play(): Unit
    fun seekTo(millis: Int): Unit
}
