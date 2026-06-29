package com.lolaspeak.lolaspeak.modules.tips.activity

import android.text.Spannable
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
interface TipsActivityInput {

    fun bindNextVideoModalData(nextVideo: TipsNextVideo): Unit
    fun closeModule(): Unit
    fun congratulate(): Unit
    fun displayFavoritesButton(visible: Boolean): Unit
    fun displayFavoritesButtonState(enabled: Boolean): Unit
    fun displayFavoritesScreen(phraseId: Int, phraseText: String, phraseTranslation: String, wordsAddedSource: FavoritesWordsAddedSource, tipId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun displayIssueReportModal(tipId: Int, contentType: IssueReportSource): Unit
    fun displayLoaderState(showLoader: Boolean): Unit
    fun displayMicButtonState(visibility: Int): Unit
    fun displayPermissionsRequest(): Unit
    fun displayProgress(idx: Int, progress: Int): Unit
    fun displayRateState(playbackSpeed: TipsPlaybackSpeed): Unit
    fun displayRecognitionAnimation(isHear: Boolean): Unit
    fun displayRecognitionPhrases(spannable: Spannable): Unit
    fun displayRecognitionProgress(progress: Float): Unit
    fun displayRecognitionProgressState(visibility: Int): Unit
    fun displaySettingsButton(visible: Boolean): Unit
    fun displaySettingsMenu(subtitles: Boolean, translations: Boolean, translationIsNeeded: Boolean): Unit
    fun displaySlowDownTooltip(): Unit
    fun displaySubtitleState(visibility: Int): Unit
    fun displaySubtitleStyles(color: Int, background: Int, favoritesButtonRes: Int): Unit
    fun displaySubtitleText(text: String): Unit
    fun displayTipsCount(count: Int): Unit
    fun displayTitle(title: String): Unit
    fun displayTranslationState(visibility: Int): Unit
    fun displayTranslationText(text: String): Unit
    fun displayVideo(src: String): Unit
    fun displayWordsCollectionSelector(): Unit
    fun hideNextVideoModal(): Unit
    fun pause(): Unit
    fun play(): Unit
    fun seekVideoTo(millis: Int): Unit
    fun setFinishedTipsCountResult(count: Int): Unit
    fun setSeekByTouchingScreenSides(enabled: Boolean): Unit
    fun setTextToSpeechEnabled(value: Boolean): Unit
    fun showNextVideoModal(): Unit
    fun startNextVideoTimer(): Unit
    fun stopNextVideoTimer(): Unit
    fun textToSpeech(word: String): Unit
}
