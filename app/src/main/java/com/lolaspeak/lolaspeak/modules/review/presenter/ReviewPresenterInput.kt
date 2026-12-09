package com.lolaspeak.lolaspeak.modules.review.presenter

import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface ReviewPresenterInput {
    fun presentLoadingProgress(progress: Int)
    fun presentVideo(src: String, isNative: Boolean)
    fun presentProgress(progress: Int)
    fun play()
    fun pause()
    fun seekTo(millis: Int)
    fun close()
    fun presentSettingMenu(
        active: Boolean,
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean
    )
    fun presentSubtitles(subtitles: Subtitles?)
    fun presentRecognitionPhrase(text: String, indices: List<WordIndex>)
    fun presentIssueReportModal(episodeId: Int)
}
