package com.lolaspeak.lolaspeak.modules.tips.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface TipsPresenterInput {
    fun presentTipsCount(count: Int)
    fun presentVideo(src: String)
    fun presentProgress(idx: Int, progress: Int)
    fun presentTitle(title: String)
    fun play()
    fun pause()
    fun closeModule()
    fun presentState(state: PracticeState)
    fun hideSubtitles()
    fun presentSubtitles(segment: SegmentData?, subtitlesEnabled: Boolean, translationsEnabled: Boolean)
    fun presentRecognitionProgress(progress: Float)
    fun presentRecognitionAnimation(isHear: Boolean)
    fun presentRecognitionPhrases(indices: List<WordIndex>)
    fun seekVideoTo(millis: Int)
    fun presentRateState(playbackSpeed: TipsPlaybackSpeed)
    fun presentSettingsMenu(subtitles: Boolean, translations: Boolean, translationIsNeeded: Boolean)
    fun congratulate()
    fun presentLoaderState(showLoader: Boolean)
    fun setSeekByTouchingScreenSides(enabled: Boolean)
    fun presentTextToSpeech(word: String)
    fun presentTextToSpeechEnabled(value: Boolean)
    fun presentIssueReportModal(tipId: Int, contentType: IssueReportSource)
    fun presentPermissionsRequest()
    fun presentSettingsButton(visible: Boolean)
    fun presentFavoritesButton(visible: Boolean)
    fun setFinishedTipsCountResult(count: Int)
    fun showNextVideoModal()
    fun hideNextVideoModal()
    fun bindNextVideoModalData(nextVideo: TipsNextVideo)
    fun startNextVideoTimer()
    fun stopNextVideoTimer()
    fun presentFavoritesButtonState(enabled: Boolean)
    fun presentFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        tipId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    )
    fun presentSlowDownTooltip()
    fun presentWordsCollectionSelector()
}
