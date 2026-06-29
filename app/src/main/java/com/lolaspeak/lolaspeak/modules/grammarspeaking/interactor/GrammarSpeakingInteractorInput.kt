package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
interface GrammarSpeakingInteractorInput {

    fun cancelUserAnswer(): Unit
    fun checkSecondLanguage(): Unit
    fun close(): Unit
    fun finishUserAnswer(): Unit
    fun initialize(): Unit
    fun onCloseClicked(): Unit
    fun onDestroy(): Unit
    fun requestContinuePractice(): Unit
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun requestGrammar(): Unit
    fun requestIssue(): Unit
    fun requestNextPractice(): Unit
    fun requestTheory(): Unit
    fun requestWordsCollectionSelector(item: GrammarSpeakingTaskItem): Unit
    fun requireRewardScreen(): Unit
    fun sendUserAnswer(): Unit
    fun startOverClicked(): Unit
    fun startOverFromReward(): Unit
    fun startUserAnswer(): Unit
    fun toggleUserAudio(): Unit
}
