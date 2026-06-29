package com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import java.util.List
interface GrammarSpeakingPresenterInput {

    fun close(): Unit
    fun presentActivityResult(nextPractice: GrammarNextPractice): Unit
    fun presentChatComponentReset(): Unit
    fun presentChatComponentWaiting(): Unit
    fun presentCongratulation(): Unit
    fun presentContinueViewHidden(): Unit
    fun presentCurrentTask(currentTask: GrammarSpeakingPhrase): Unit
    fun presentEmptyResult(): Unit
    fun presentFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun presentFinishView(): Unit
    fun presentGrammar(sentence: String, targetSentence: String, grammarTask: String, assignmentText: String): Unit
    fun presentHintButtonState(visible: Boolean): Unit
    fun presentIssueReportModal(grammarSpeakingId: Int): Unit
    fun presentLanguagesScreen(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentProgressBarProgress(progress: Int): Unit
    fun presentProgressBarTotal(totalPhrasesCount: Int): Unit
    fun presentRecognitionError(): Unit
    fun presentRecordingFinished(): Unit
    fun presentReplayUserAudioButtonState(isPlaying: Boolean): Unit
    fun presentRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit
    fun presentStartOverView(): Unit
    fun presentTaskItems(taskItems: List<GrammarSpeakingTaskItem>): Unit
    fun presentTaskResult(recognizedText: String, isCorrect: Boolean): Unit
    fun presentTheory(theoryId: Int, isAiContent: Boolean): Unit
    fun presentTheoryButtonState(visible: Boolean): Unit
    fun presentTryAgainView(): Unit
    fun presentUserAudioPreview(filepath: String): Unit
    fun presentUserInputControlsView(): Unit
    fun presentUserInputControlsViewHidden(): Unit
    fun presentUserIsSpeaking(isSpeaking: Boolean): Unit
    fun presentUserSpeechAmplitude(amplitude: Int): Unit
    fun presentWordsCollectionSelector(): Unit
}
