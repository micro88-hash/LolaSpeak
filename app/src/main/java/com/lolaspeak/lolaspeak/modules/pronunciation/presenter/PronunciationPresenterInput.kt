package com.lolaspeak.lolaspeak.modules.pronunciation.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult

interface PronunciationPresenterInput {
    fun close()
    fun presentState(state: PronunciationState)
    fun presentRecognitionResult(recognitionResult: ProcessedPronunciationResult)
    fun presentPhrases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean)
    fun stopNativeSpeakerPlayer()
    fun presentScoreResult(score: Int, previousScore: Int)
    fun presentUserIsSpeaking(value: Boolean)
    fun presentUserSpeechAmplitude(value: Int)
    fun presentReplayButtonPlay()
    fun presentReplayButtonStop()
    fun hideReplayButton()
    fun showLoader()
    fun hideLoader()
    fun setPronunciationCardSoundsEnabled(enabled: Boolean)
    fun setActivityResult(pronunciationScore: Int, completedCount: Int)
    fun presentScrollProgress(progress: Int)
    fun presentNextPhrase()
    fun presentPrevPhrase()
    fun presentNextButtonText(isLast: Boolean)
    fun presentBottomButtons(isFirst: Boolean)
    fun releaseResources()
    fun presentTextToSpeech(word: String)
    fun presentCongratulation(progressDelta: Int)
    fun presentIssueReportModal(phraseId: Int)
    fun presentDifficulty(isBeginnerModel: Boolean)
    fun presentTooDifficultWizard(visible: Boolean)
    fun presentDetailsButton(visible: Boolean, active: Boolean)
    fun presentPronunciationDetails(
        phraseText: String,
        phraseId: Int,
        phraseTranscription: String,
        pronunciationResults: List<Float>,
        sensitivity: Int,
        transcriptionElements: ArrayList<TranscriptionElement>,
    )
    fun stopCongratulation()
    fun presentRecognitionPhrase(phrase: String, indices: List<WordIndex>)
    fun presentFavoritesAdd(
        phraseId: Int,
        phraseText: String,
        translation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    )
    fun stopVideo()
    fun playVideo(coverVideo: String)
    fun playLocalVideo(index: Int)
    fun presentTapAndSpeakTooltip()
    fun presentFirstResultTooltips()
    fun presentSecondPhraseTooltips(translationsEnabled: Boolean)
    fun presentReplayButtonTooltip()
    fun presentWordsCollectionSelector()
}
