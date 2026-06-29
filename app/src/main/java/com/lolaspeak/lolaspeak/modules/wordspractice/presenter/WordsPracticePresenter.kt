package com.lolaspeak.lolaspeak.modules.wordspractice.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference
import java.util.List
class WordsPracticePresenter : WordsPracticePresenterInput {
    private var k: ,
    fun WordsPracticePresenter(activity: WeakReference<WordsPracticeActivityInput>): public {
        activity = activity
    }
    fun presentCounter(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayCounter()
    }
    fun presentPermissionRequest(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayPermissionRequest()
    }
    fun close(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.close()
    }
    fun presentWordsPracticeItems(items: List<WordsPracticeItem>): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayWordsPracticeItems(items)
    }
    fun presentEmptyPracticeItems(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayEmptyPracticeItems()
    }
    fun stopAudio(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.stopAudio()
    }
    fun showLoader(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.showLoader()
    }
    fun hideLoader(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.hideLoader()
    }
    fun presentPracticeItem(index: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayPracticeItem(index)
    }
    fun presentPracticeItemCheck(index: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayPracticeItemCheck(index)
    }
    fun releaseResources(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.releaseResources()
    }
    fun presentWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayWordsIssueReportModal(contentId, extendedType, extendedContent)
    }
    fun presentGrammarIssueReportModal(contentId: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayGrammarIssueReportModal(contentId)
    }
    fun presentNextButtonState(visible: Boolean): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayNextButtonState(visible)
    }
    fun presentBottomGradient(visible: Boolean, correct: Boolean): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayBottomGradient(visible, correct)
    }
    fun presentTextToSpeech(word: String): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayTextToSpeech(word)
    }
    fun presentVoiceOver(audio: String): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayVoiceOver(audio)
    }
    fun presentWordAudioDone(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayWordAudioDone()
    }
    fun presentSpacedRepetitionModal(visible: Boolean): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displaySpacedRepetitionModal(visible)
    }
    fun presentRewardScreen(words: List<Integer>, correctAmount: Int, exercisesAmount: Int, wordsLearnedBeforePractice: Int, wordsInProgressBeforePractice: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayRewardScreen(words, correctAmount, exercisesAmount, wordsLearnedBeforePractice, wordsInProgressBeforePractice)
    }
    fun presentGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayGrammarRewardScreen(quality, nextPracticeAvailable)
    }
    fun presentActivityPackIdAndWordsResult(packId: Int, words: List<Integer>): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayActivityPackIdAndWordsResult(packId, words)
    }
    fun presentRecognitionResult(index: Int, textSource: String, hypothesis: String, indices: List<WordIndex>): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayRecognitionResult(index, textSource, hypothesis, indices)
    }
    fun presentRecognitionProcessing(index: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayRecognitionProcessing(index)
    }
    fun presentRecordingFinished(index: Int, filepath: String): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayRecordingFinished(index, filepath)
    }
    fun presentFinalRecognitionResult(index: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayFinalRecognitionResult(index)
    }
    fun presentRecognitionError(index: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayRecognitionError(index)
    }
    fun presentUserIsSpeaking(index: Int, speaking: Boolean): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayUserIsSpeaking(index, speaking)
    }
    fun presentUserSpeechAmplitude(index: Int, amplitude: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayUserSpeechAmplitude(index, amplitude)
    }
    fun presentExtraRecognitionText(index: Int, recognizedText: String): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayExtraRecognitionText(index, recognizedText)
    }
    fun presentCantSpeakHint(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayCantSpeakHint()
    }
    fun presentLanguagesScreen(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayLanguagesScreen()
    }
    fun presentActivityNextPracticeResult(nextPractice: GrammarNextPractice): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayActivityNextPracticeResult(nextPractice)
    }
    fun presentTheoryButtonState(visible: Boolean): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayTheoryButtonState(visible)
    }
    fun presentTheory(theoryId: Int): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.displayTheory(theoryId)
    }
    fun playCongratulationAudio(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.playCongratulationAudio()
    }
    fun stopCongratulationAudio(): Unit {
        val wordsPracticeActivityInput: WordsPracticeActivityInput = activity.get()
        if (wordsPracticeActivityInput != null) {
        wordsPracticeActivityInput.stopCongratulationAudio()
    }
}
