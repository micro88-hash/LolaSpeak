package com.lolaspeak.lolaspeak.modules.review.presenter

import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
interface ReviewPresenterInput {

    fun close(): Unit
    fun pause(): Unit
    fun play(): Unit
    fun presentIssueReportModal(episodeId: Int): Unit
    fun presentLoadingProgress(progress: Int): Unit
    fun presentProgress(progress: Int): Unit
    fun presentRecognitionPhrase(text: String, indices: List<WordIndex>): Unit
    fun presentSettingMenu(active: Boolean, translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean): Unit
    fun presentSubtitles(subtitles: Subtitles): Unit
    fun presentVideo(src: String, isNative: Boolean): Unit
    fun seekTo(millis: Int): Unit
}
