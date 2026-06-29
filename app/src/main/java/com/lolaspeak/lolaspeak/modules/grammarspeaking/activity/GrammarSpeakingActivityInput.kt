package com.lolaspeak.lolaspeak.modules.grammarspeaking.activity

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import java.util.List
interface GrammarSpeakingActivityInput {

    fun close(): Unit
    fun displayActivityResult(nextPractice: GrammarNextPractice): Unit
    fun displayChatComponentReset(): Unit
    fun displayChatComponentWaiting(): Unit
    fun displayCongratulation(): Unit
    fun displayContinueViewHidden(): Unit
    fun displayEmptyResult(): Unit
    fun displayFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun displayFinishView(): Unit
    fun displayGrammar(sentence: String, targetSentence: String, grammarTask: String, assignmentText: String): Unit
    fun displayHintButtonState(visible: Boolean): Unit
    fun displayHintText(currentTask: GrammarSpeakingPhrase): Unit
    fun displayIssueReportModal(grammarSpeakingId: Int): Unit
    fun displayLanguagesScreen(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayProgressBarProgress(progress: Int): Unit
    fun displayProgressBarTotal(totalPhrasesCount: Int): Unit
    fun displayRecognitionError(): Unit
    fun displayRecordingFinished(): Unit
    fun displayReplayUserAudioButtonState(isPlaying: Boolean): Unit
    fun displayRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit
    fun displayStartOverView(): Unit
    fun displayTaskItems(taskItems: List<GrammarSpeakingTaskItem>): Unit
    fun displayTaskResult(recognizedText: String, isCorrect: Boolean): Unit
    fun displayTheory(theoryId: Int, isAiContent: Boolean): Unit
    fun displayTheoryButtonState(visible: Boolean): Unit
    fun displayTryAgainView(): Unit
    fun displayUserAudioPreview(filepath: String): Unit
    fun displayUserInputControlsView(): Unit
    fun displayUserInputControlsViewHidden(): Unit
    fun displayUserIsSpeaking(isSpeaking: Boolean): Unit
    fun displayUserSpeechAmplitude(amplitude: Int): Unit
    fun displayWordsCollectionSelector(): Unit
}
