package com.lolaspeak.lolaspeak.modules.pronunciation.activity

import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.util.ArrayList
import java.util.List
interface PronunciationActivityInput {

    fun close(): Unit
    fun displayBottomButtons(isFirst: Boolean): Unit
    fun displayCongratulation(progressDelta: Int): Unit
    fun displayDetailsButton(visible: Boolean, active: Boolean): Unit
    fun displayDifficulty(isBeginnerModel: Boolean): Unit
    fun displayFavoritesAdd(phraseId: Int, phraseText: String, translation: String, wordsAddedSource: FavoritesWordsAddedSource, packId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun displayFirstResultTooltips(): Unit
    fun displayInitialState(): Unit
    fun displayIssueReportModal(phraseId: Int): Unit
    fun displayNextButtonText(isLast: Boolean): Unit
    fun displayNextPhrase(): Unit
    fun displayPhases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean): Unit
    fun displayPrevPhrase(): Unit
    fun displayPronunciationDetails(phraseText: String, phraseId: Int, phraseTranscription: String, pronunciationResults: List<Float>, sensitivity: Int, transcriptionElements: ArrayList<TranscriptionElement>): Unit
    fun displayRecognitionPhrase(phrase: String, indices: List<WordIndex>): Unit
    fun displayRecognitionResult(recognitionResult: ProcessedPronunciationResult): Unit
    fun displayRecognitionState(): Unit
    fun displayRecordingState(): Unit
    fun displayReplayButtonPlay(): Unit
    fun displayReplayButtonStop(): Unit
    fun displayReplayButtonTooltip(): Unit
    fun displayScoreResult(score: Int, previousScore: Int): Unit
    fun displayScrollProgress(progress: Int): Unit
    fun displaySecondPhraseTooltips(translationsEnabled: Boolean): Unit
    fun displayStoppedState(): Unit
    fun displayTapAndSpeakTooltip(): Unit
    fun displayTooDifficultWizard(visible: Boolean): Unit
    fun displayUserIsSpeaking(value: Boolean): Unit
    fun displayUserSpeechAmplitude(value: Int): Unit
    fun displayWordsCollectionSelector(): Unit
    fun hideLoader(): Unit
    fun hideReplayButtonPlay(): Unit
    fun hideReplayButtonStop(): Unit
    fun playLocalVideo(index: Int): Unit
    fun playVideo(coverVideo: String): Unit
    fun releaseResources(): Unit
    fun setActivityResult(pronunciationScore: Int, completedCount: Int): Unit
    fun setPronunciationCardSoundsEnabled(value: Boolean): Unit
    fun showLoader(): Unit
    fun stopCongratulation(): Unit
    fun stopNativeSpeakerPlayer(): Unit
    fun stopVideo(): Unit
    fun textToSpeech(word: String): Unit
}
