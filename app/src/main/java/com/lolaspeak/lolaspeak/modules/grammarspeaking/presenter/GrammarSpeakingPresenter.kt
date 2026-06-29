package com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter

import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import java.lang.ref.WeakReference
import java.util.List
class GrammarSpeakingPresenter : GrammarSpeakingPresenterInput {
    private var k: ,
    fun GrammarSpeakingPresenter(activity: WeakReference<GrammarSpeakingActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayLoaderState(visible)
    }
    fun presentLanguagesScreen(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayLanguagesScreen()
    }
    fun presentReplayUserAudioButtonState(isPlaying: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayReplayUserAudioButtonState(isPlaying)
    }
    fun presentProgressBarTotal(totalPhrasesCount: Int): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayProgressBarTotal(totalPhrasesCount)
    }
    fun presentProgressBarProgress(progress: Int): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayProgressBarProgress(progress)
    }
    fun presentTaskItems(taskItems: List<GrammarSpeakingTaskItem>): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayTaskItems(taskItems)
    }
    fun presentCurrentTask(currentTask: GrammarSpeakingPhrase): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayHintText(currentTask)
    }
    fun presentHintButtonState(visible: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayHintButtonState(visible)
    }
    fun presentTryAgainView(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayTryAgainView()
    }
    fun presentStartOverView(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayStartOverView()
    }
    fun presentUserInputControlsView(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayUserInputControlsView()
    }
    fun presentUserInputControlsViewHidden(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayUserInputControlsViewHidden()
    }
    fun presentContinueViewHidden(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayContinueViewHidden()
    }
    fun presentEmptyResult(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayEmptyResult()
    }
    fun presentWordsCollectionSelector(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayWordsCollectionSelector()
    }
    fun presentFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
    fun presentRecordingFinished(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayRecordingFinished()
    }
    fun presentRecognitionError(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayRecognitionError()
    }
    fun presentUserIsSpeaking(isSpeaking: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayUserIsSpeaking(isSpeaking)
    }
    fun presentUserSpeechAmplitude(amplitude: Int): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayUserSpeechAmplitude(amplitude)
    }
    fun presentUserAudioPreview(filepath: String): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayUserAudioPreview(filepath)
    }
    fun presentTaskResult(recognizedText: String, isCorrect: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayTaskResult(recognizedText, isCorrect)
    }
    fun presentFinishView(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayFinishView()
    }
    fun presentRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayRewardScreen(quality, nextPracticeAvailable)
    }
    fun presentChatComponentWaiting(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayChatComponentWaiting()
    }
    fun presentChatComponentReset(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayChatComponentReset()
    }
    fun presentGrammar(sentence: String, targetSentence: String, grammarTask: String, assignmentText: String): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayGrammar(sentence, targetSentence, grammarTask, assignmentText)
    }
    fun presentIssueReportModal(grammarSpeakingId: Int): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayIssueReportModal(grammarSpeakingId)
    }
    fun presentTheoryButtonState(visible: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayTheoryButtonState(visible)
    }
    fun presentTheory(theoryId: Int, isAiContent: Boolean): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayTheory(theoryId, isAiContent)
    }
    fun presentActivityResult(nextPractice: GrammarNextPractice): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayActivityResult(nextPractice)
    }
    fun presentCongratulation(): Unit {
        val grammarSpeakingActivityInput: GrammarSpeakingActivityInput = activity.get()
        if (grammarSpeakingActivityInput != null) {
        grammarSpeakingActivityInput.displayCongratulation()
    }
}
