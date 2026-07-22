package com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter

import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import java.lang.ref.WeakReference

class GrammarSpeakingPresenter(
    private val activity: WeakReference<GrammarSpeakingActivityInput>
) : GrammarSpeakingPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentLanguagesScreen() {
        activity.get()?.displayLanguagesScreen()
    }

    override fun presentReplayUserAudioButtonState(isPlaying: Boolean) {
        activity.get()?.displayReplayUserAudioButtonState(isPlaying)
    }

    override fun presentProgressBarTotal(totalPhrasesCount: Int) {
        activity.get()?.displayProgressBarTotal(totalPhrasesCount)
    }

    override fun presentProgressBarProgress(progress: Int) {
        activity.get()?.displayProgressBarProgress(progress)
    }

    override fun presentTaskItems(taskItems: List<GrammarSpeakingTaskItem>) {
        activity.get()?.displayTaskItems(taskItems)
    }

    override fun presentCurrentTask(currentTask: GrammarSpeakingPhrase) {
        activity.get()?.displayHintText(currentTask)
    }

    override fun presentHintButtonState(visible: Boolean) {
        activity.get()?.displayHintButtonState(visible)
    }

    override fun presentTryAgainView() {
        activity.get()?.displayTryAgainView()
    }

    override fun presentStartOverView() {
        activity.get()?.displayStartOverView()
    }

    override fun presentUserInputControlsView() {
        activity.get()?.displayUserInputControlsView()
    }

    override fun presentUserInputControlsViewHidden() {
        activity.get()?.displayUserInputControlsViewHidden()
    }

    override fun presentContinueViewHidden() {
        activity.get()?.displayContinueViewHidden()
    }

    override fun presentEmptyResult() {
        activity.get()?.displayEmptyResult()
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun presentFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        activity.get()?.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }

    override fun presentRecordingFinished() {
        activity.get()?.displayRecordingFinished()
    }

    override fun presentRecognitionError() {
        activity.get()?.displayRecognitionError()
    }

    override fun presentUserIsSpeaking(isSpeaking: Boolean) {
        activity.get()?.displayUserIsSpeaking(isSpeaking)
    }

    override fun presentUserSpeechAmplitude(amplitude: Int) {
        activity.get()?.displayUserSpeechAmplitude(amplitude)
    }

    override fun presentUserAudioPreview(filepath: String) {
        activity.get()?.displayUserAudioPreview(filepath)
    }

    override fun presentTaskResult(recognizedText: String, isCorrect: Boolean) {
        activity.get()?.displayTaskResult(recognizedText, isCorrect)
    }

    override fun presentFinishView() {
        activity.get()?.displayFinishView()
    }

    override fun presentRewardScreen(quality: Int, nextPracticeAvailable: Boolean) {
        activity.get()?.displayRewardScreen(quality, nextPracticeAvailable)
    }

    override fun presentChatComponentWaiting() {
        activity.get()?.displayChatComponentWaiting()
    }

    override fun presentChatComponentReset() {
        activity.get()?.displayChatComponentReset()
    }

    override fun presentGrammar(
        sentence: String,
        targetSentence: String,
        grammarTask: String,
        assignmentText: String
    ) {
        activity.get()?.displayGrammar(sentence, targetSentence, grammarTask, assignmentText)
    }

    override fun presentIssueReportModal(grammarSpeakingId: Int) {
        activity.get()?.displayIssueReportModal(grammarSpeakingId)
    }

    override fun presentTheoryButtonState(visible: Boolean) {
        activity.get()?.displayTheoryButtonState(visible)
    }

    override fun presentTheory(theoryId: Int, isAiContent: Boolean) {
        activity.get()?.displayTheory(theoryId, isAiContent)
    }

    override fun presentActivityResult(nextPractice: GrammarNextPractice) {
        activity.get()?.displayActivityResult(nextPractice)
    }

    override fun presentCongratulation() {
        activity.get()?.displayCongratulation()
    }
}
