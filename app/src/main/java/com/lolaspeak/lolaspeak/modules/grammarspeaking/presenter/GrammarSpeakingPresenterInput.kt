package com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase

interface GrammarSpeakingPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentLanguagesScreen()
    fun presentReplayUserAudioButtonState(isPlaying: Boolean)
    fun presentProgressBarTotal(totalPhrasesCount: Int)
    fun presentProgressBarProgress(progress: Int)
    fun presentTaskItems(taskItems: List<GrammarSpeakingTaskItem>)
    fun presentCurrentTask(currentTask: GrammarSpeakingPhrase)
    fun presentHintButtonState(visible: Boolean)
    fun presentTryAgainView()
    fun presentStartOverView()
    fun presentUserInputControlsView()
    fun presentUserInputControlsViewHidden()
    fun presentContinueViewHidden()
    fun presentEmptyResult()
    fun presentWordsCollectionSelector()
    fun presentFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
    fun presentRecordingFinished()
    fun presentRecognitionError()
    fun presentUserIsSpeaking(isSpeaking: Boolean)
    fun presentUserSpeechAmplitude(amplitude: Int)
    fun presentUserAudioPreview(filepath: String)
    fun presentTaskResult(recognizedText: String, isCorrect: Boolean)
    fun presentFinishView()
    fun presentRewardScreen(quality: Int, nextPracticeAvailable: Boolean)
    fun presentChatComponentWaiting()
    fun presentChatComponentReset()
    fun presentGrammar(
        sentence: String,
        targetSentence: String,
        grammarTask: String,
        assignmentText: String
    )
    fun presentIssueReportModal(grammarSpeakingId: Int)
    fun presentTheoryButtonState(visible: Boolean)
    fun presentTheory(theoryId: Int, isAiContent: Boolean)
    fun presentActivityResult(nextPractice: GrammarNextPractice)
    fun presentCongratulation()
}
