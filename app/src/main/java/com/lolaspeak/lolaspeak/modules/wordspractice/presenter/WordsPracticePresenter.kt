package com.lolaspeak.lolaspeak.modules.wordspractice.presenter

import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class WordsPracticePresenter(
    private val activity: WeakReference<WordsPracticeActivityInput>,
) : WordsPracticePresenterInput {

    override fun presentCounter() {
        activity.get()?.displayCounter()
    }

    override fun presentPermissionRequest() {
        activity.get()?.displayPermissionRequest()
    }

    override fun close() {
        activity.get()?.close()
    }

    override fun presentWordsPracticeItems(items: List<WordsPracticeItem>) {
        activity.get()?.displayWordsPracticeItems(items)
    }

    override fun presentEmptyPracticeItems() {
        activity.get()?.displayEmptyPracticeItems()
    }

    override fun stopAudio() {
        activity.get()?.stopAudio()
    }

    override fun showLoader() {
        activity.get()?.showLoader()
    }

    override fun hideLoader() {
        activity.get()?.hideLoader()
    }

    override fun presentPracticeItem(index: Int) {
        activity.get()?.displayPracticeItem(index)
    }

    override fun presentPracticeItemCheck(index: Int) {
        activity.get()?.displayPracticeItemCheck(index)
    }

    override fun releaseResources() {
        activity.get()?.releaseResources()
    }

    override fun presentWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String) {
        activity.get()?.displayWordsIssueReportModal(contentId, extendedType, extendedContent)
    }

    override fun presentGrammarIssueReportModal(contentId: Int) {
        activity.get()?.displayGrammarIssueReportModal(contentId)
    }

    override fun presentNextButtonState(visible: Boolean) {
        activity.get()?.displayNextButtonState(visible)
    }

    override fun presentBottomGradient(visible: Boolean, correct: Boolean) {
        activity.get()?.displayBottomGradient(visible, correct)
    }

    override fun presentTextToSpeech(word: String) {
        activity.get()?.displayTextToSpeech(word)
    }

    override fun presentVoiceOver(audio: String) {
        activity.get()?.displayVoiceOver(audio)
    }

    override fun presentWordAudioDone() {
        activity.get()?.displayWordAudioDone()
    }

    override fun presentSpacedRepetitionModal(visible: Boolean) {
        activity.get()?.displaySpacedRepetitionModal(visible)
    }

    override fun presentRewardScreen(
        words: List<Int>,
        correctAmount: Int,
        exercisesAmount: Int,
        wordsLearnedBeforePractice: Int,
        wordsInProgressBeforePractice: Int,
    ) {
        activity.get()?.displayRewardScreen(
            words,
            correctAmount,
            exercisesAmount,
            wordsLearnedBeforePractice,
            wordsInProgressBeforePractice,
        )
    }

    override fun presentGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean) {
        activity.get()?.displayGrammarRewardScreen(quality, nextPracticeAvailable)
    }

    override fun presentActivityPackIdAndWordsResult(packId: Int, words: List<Int>) {
        activity.get()?.displayActivityPackIdAndWordsResult(packId, words)
    }

    override fun presentRecognitionResult(
        index: Int,
        textSource: String,
        hypothesis: String,
        indices: List<WordIndex>,
    ) {
        activity.get()?.displayRecognitionResult(index, textSource, hypothesis, indices)
    }

    override fun presentRecognitionProcessing(index: Int) {
        activity.get()?.displayRecognitionProcessing(index)
    }

    override fun presentRecordingFinished(index: Int, filepath: String) {
        activity.get()?.displayRecordingFinished(index, filepath)
    }

    override fun presentFinalRecognitionResult(index: Int) {
        activity.get()?.displayFinalRecognitionResult(index)
    }

    override fun presentRecognitionError(index: Int) {
        activity.get()?.displayRecognitionError(index)
    }

    override fun presentUserIsSpeaking(index: Int, speaking: Boolean) {
        activity.get()?.displayUserIsSpeaking(index, speaking)
    }

    override fun presentUserSpeechAmplitude(index: Int, amplitude: Int) {
        activity.get()?.displayUserSpeechAmplitude(index, amplitude)
    }

    override fun presentExtraRecognitionText(index: Int, recognizedText: String) {
        activity.get()?.displayExtraRecognitionText(index, recognizedText)
    }

    override fun presentCantSpeakHint() {
        activity.get()?.displayCantSpeakHint()
    }

    override fun presentActivityNextPracticeResult(nextPractice: GrammarNextPractice) {
        activity.get()?.displayActivityNextPracticeResult(nextPractice)
    }

    override fun presentTheoryButtonState(visible: Boolean) {
        activity.get()?.displayTheoryButtonState(visible)
    }

    override fun presentTheory(theoryId: Int) {
        activity.get()?.displayTheory(theoryId)
    }

    override fun playCongratulationAudio() {
        activity.get()?.playCongratulationAudio()
    }

    override fun stopCongratulationAudio() {
        activity.get()?.stopCongratulationAudio()
    }
}
