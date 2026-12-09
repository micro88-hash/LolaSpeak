package com.lolaspeak.lolaspeak.modules.review.activity

import android.net.Uri
import android.text.Spannable
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles

interface ReviewActivityInput {

    fun close()
    fun displayIssueReportModal(episodeId: Int)
    fun displayLoadingProgress(progress: Int, label: String, description: String)
    fun displayProgress(progress: Int)
    fun displayRecognitionPhrase(spannable: Spannable)
    fun displaySettingMenu(
        active: Boolean,
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean
    )
    fun displaySubtitles(subtitles: Subtitles)
    fun displayVideo(uri: Uri, isNative: Boolean)
    fun pause()
    fun play()
    fun seekTo(millis: Int)
}
