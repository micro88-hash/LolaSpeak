package com.lolaspeak.lolaspeak.modules.pronunciation.presenter

import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.util.ArrayList
import java.util.List
interface PronunciationPresenterInput {

    fun close(): Unit
    fun hideLoader(): Unit
    fun hideReplayButton(): Unit
    fun playLocalVideo(index: Int): Unit
    fun playVideo(coverVideo: String): Unit
    fun presentBottomButtons(isFirst: Boolean): Unit
    fun presentCongratulation(progressDelta: Int): Unit
    fun presentDetailsButton(visible: Boolean, active: Boolean): Unit
    fun presentDifficulty(isBeginnerModel: Boolean): Unit
    fun presentFavoritesAdd(phraseId: Int, phraseText: String, translation: String, wordsAddedSource: FavoritesWordsAddedSource, packId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun presentFirstResultTooltips(): Unit
    fun presentIssueReportModal(phraseId: Int): Unit
    fun presentNextButtonText(isLast: Boolean): Unit
    fun presentNextPhrase(): Unit
    fun presentPhrases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean): Unit
    fun presentPrevPhrase(): Unit
    fun presentPronunciationDetails(phraseText: String, phraseId: Int, phraseTranscription: String, pronunciationResults: List<Float>, sensitivity: Int, transcriptionElements: ArrayList<TranscriptionElement>): Unit
    fun presentRecognitionPhrase(phrase: String, indices: List<WordIndex>): Unit
    fun presentRecognitionResult(recognitionResult: ProcessedPronunciationResult): Unit
    fun presentReplayButtonPlay(): Unit
    fun presentReplayButtonStop(): Unit
    fun presentReplayButtonTooltip(): Unit
    fun presentScoreResult(score: Int, previousScore: Int): Unit
    fun presentScrollProgress(progress: Int): Unit
    fun presentSecondPhraseTooltips(translationsEnabled: Boolean): Unit
    fun presentState(state: PronunciationState): Unit
    fun presentTapAndSpeakTooltip(): Unit
    fun presentTextToSpeech(word: String): Unit
    fun presentTooDifficultWizard(visible: Boolean): Unit
    fun presentUserIsSpeaking(value: Boolean): Unit
    fun presentUserSpeechAmplitude(value: Int): Unit
    fun presentWordsCollectionSelector(): Unit
    fun releaseResources(): Unit
    fun setActivityResult(pronunciationScore: Int, completedCount: Int): Unit
    fun setPronunciationCardSoundsEnabled(enabled: Boolean): Unit
    fun showLoader(): Unit
    fun stopCongratulation(): Unit
    fun stopNativeSpeakerPlayer(): Unit
    fun stopVideo(): Unit
}
