package com.lolaspeak.lolaspeak.modules.pronunciation.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.lang.ref.WeakReference

class PronunciationPresenter(
    private val activity: WeakReference<PronunciationActivityInput>,
) : PronunciationPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentState(state: PronunciationState) {
        when (state) {
            PronunciationState.INITIAL -> activity.get()?.displayInitialState()
            PronunciationState.STOPPED -> activity.get()?.displayStoppedState()
            PronunciationState.RECORDING -> activity.get()?.displayRecordingState()
            PronunciationState.RECOGNITION -> activity.get()?.displayRecognitionState()
        }
    }

    override fun presentRecognitionResult(recognitionResult: ProcessedPronunciationResult) {
        activity.get()?.displayRecognitionResult(recognitionResult)
    }

    override fun presentPhrases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean) {
        activity.get()?.displayPhases(phrases, translationsEnabled)
    }

    override fun stopNativeSpeakerPlayer() {
        activity.get()?.stopNativeSpeakerPlayer()
    }

    override fun presentScoreResult(score: Int, previousScore: Int) {
        activity.get()?.displayScoreResult(score, previousScore)
    }

    override fun presentUserIsSpeaking(value: Boolean) {
        activity.get()?.displayUserIsSpeaking(value)
    }

    override fun presentUserSpeechAmplitude(value: Int) {
        activity.get()?.displayUserSpeechAmplitude(value)
    }

    override fun presentReplayButtonPlay() {
        activity.get()?.displayReplayButtonPlay()
        activity.get()?.hideReplayButtonStop()
    }

    override fun presentReplayButtonStop() {
        activity.get()?.displayReplayButtonStop()
        activity.get()?.hideReplayButtonPlay()
    }

    override fun hideReplayButton() {
        activity.get()?.hideReplayButtonPlay()
        activity.get()?.hideReplayButtonStop()
    }

    override fun showLoader() {
        activity.get()?.showLoader()
    }

    override fun hideLoader() {
        activity.get()?.hideLoader()
    }

    override fun setPronunciationCardSoundsEnabled(enabled: Boolean) {
        activity.get()?.setPronunciationCardSoundsEnabled(enabled)
    }

    override fun setActivityResult(pronunciationScore: Int, completedCount: Int) {
        activity.get()?.setActivityResult(pronunciationScore, completedCount)
    }

    override fun presentScrollProgress(progress: Int) {
        activity.get()?.displayScrollProgress(progress)
    }

    override fun presentNextPhrase() {
        activity.get()?.displayNextPhrase()
    }

    override fun presentPrevPhrase() {
        activity.get()?.displayPrevPhrase()
    }

    override fun presentNextButtonText(isLast: Boolean) {
        activity.get()?.displayNextButtonText(isLast)
    }

    override fun presentBottomButtons(isFirst: Boolean) {
        activity.get()?.displayBottomButtons(isFirst)
    }

    override fun releaseResources() {
        activity.get()?.releaseResources()
    }

    override fun presentTextToSpeech(word: String) {
        activity.get()?.textToSpeech(word)
    }

    override fun presentCongratulation(progressDelta: Int) {
        activity.get()?.displayCongratulation(progressDelta)
    }

    override fun presentIssueReportModal(phraseId: Int) {
        activity.get()?.displayIssueReportModal(phraseId)
    }

    override fun presentDifficulty(isBeginnerModel: Boolean) {
        activity.get()?.displayDifficulty(isBeginnerModel)
    }

    override fun presentTooDifficultWizard(visible: Boolean) {
        activity.get()?.displayTooDifficultWizard(visible)
    }

    override fun presentDetailsButton(visible: Boolean, active: Boolean) {
        activity.get()?.displayDetailsButton(visible, active)
    }

    override fun presentPronunciationDetails(
        phraseText: String,
        phraseId: Int,
        phraseTranscription: String,
        pronunciationResults: List<Float>,
        sensitivity: Int,
        transcriptionElements: ArrayList<TranscriptionElement>,
    ) {
        activity.get()?.displayPronunciationDetails(
            phraseText,
            phraseId,
            phraseTranscription,
            pronunciationResults,
            sensitivity,
            transcriptionElements,
        )
    }

    override fun stopCongratulation() {
        activity.get()?.stopCongratulation()
    }

    override fun presentRecognitionPhrase(phrase: String, indices: List<WordIndex>) {
        activity.get()?.displayRecognitionPhrase(phrase, indices)
    }

    override fun presentFavoritesAdd(
        phraseId: Int,
        phraseText: String,
        translation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        activity.get()?.displayFavoritesAdd(
            phraseId,
            phraseText,
            translation,
            wordsAddedSource,
            packId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun stopVideo() {
        activity.get()?.stopVideo()
    }

    override fun playVideo(coverVideo: String) {
        activity.get()?.playVideo(coverVideo)
    }

    override fun playLocalVideo(index: Int) {
        activity.get()?.playLocalVideo(index)
    }

    override fun presentTapAndSpeakTooltip() {
        activity.get()?.displayTapAndSpeakTooltip()
    }

    override fun presentFirstResultTooltips() {
        activity.get()?.displayFirstResultTooltips()
    }

    override fun presentSecondPhraseTooltips(translationsEnabled: Boolean) {
        activity.get()?.displaySecondPhraseTooltips(translationsEnabled)
    }

    override fun presentReplayButtonTooltip() {
        activity.get()?.displayReplayButtonTooltip()
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }
}
