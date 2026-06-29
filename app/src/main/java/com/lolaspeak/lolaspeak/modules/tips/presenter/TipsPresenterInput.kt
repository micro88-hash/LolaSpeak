package com.lolaspeak.lolaspeak.modules.tips.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
interface TipsPresenterInput {

    fun bindNextVideoModalData(nextVideo: TipsNextVideo): Unit
    fun closeModule(): Unit
    fun congratulate(): Unit
    fun hideNextVideoModal(): Unit
    fun hideSubtitles(): Unit
    fun pause(): Unit
    fun play(): Unit
    fun presentFavoritesButton(visible: Boolean): Unit
    fun presentFavoritesButtonState(enabled: Boolean): Unit
    fun presentFavoritesScreen(phraseId: Int, phraseText: String, phraseTranslation: String, wordsAddedSource: FavoritesWordsAddedSource, tipId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun presentIssueReportModal(tipId: Int, contentType: IssueReportSource): Unit
    fun presentLoaderState(showLoader: Boolean): Unit
    fun presentPermissionsRequest(): Unit
    fun presentProgress(idx: Int, progress: Int): Unit
    fun presentRateState(playbackSpeed: TipsPlaybackSpeed): Unit
    fun presentRecognitionAnimation(isHear: Boolean): Unit
    fun presentRecognitionPhrases(indices: List<WordIndex>): Unit
    fun presentRecognitionProgress(progress: Float): Unit
    fun presentSettingsButton(visible: Boolean): Unit
    fun presentSettingsMenu(subtitles: Boolean, translations: Boolean, translationIsNeeded: Boolean): Unit
    fun presentSlowDownTooltip(): Unit
    fun presentState(state: PracticeState): Unit
    fun presentSubtitles(segment: SegmentData, subtitlesEnabled: Boolean, translationsEnabled: Boolean): Unit
    fun presentTextToSpeech(word: String): Unit
    fun presentTextToSpeechEnabled(value: Boolean): Unit
    fun presentTipsCount(count: Int): Unit
    fun presentTitle(title: String): Unit
    fun presentVideo(src: String): Unit
    fun presentWordsCollectionSelector(): Unit
    fun seekVideoTo(millis: Int): Unit
    fun setFinishedTipsCountResult(count: Int): Unit
    fun setSeekByTouchingScreenSides(enabled: Boolean): Unit
    fun showNextVideoModal(): Unit
    fun startNextVideoTimer(): Unit
    fun stopNextVideoTimer(): Unit
}
