package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface GrammarSpeakingInteractorInput {

    fun checkSecondLanguage(): Unit
    fun initialize(): Unit
    fun onCloseClicked(): Unit
    fun close(): Unit
    fun onDestroy(): Unit
    fun toggleUserAudio(): Unit
    fun startOverFromReward(): Unit
    fun startOverClicked(): Unit
    fun requestContinuePractice(): Unit
    fun requestWordsCollectionSelector(item: GrammarSpeakingTaskItem): Unit
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun startUserAnswer(): Unit
    fun finishUserAnswer(): Unit
    fun sendUserAnswer(): Unit
    fun cancelUserAnswer(): Unit
    fun requireRewardScreen(): Unit
    fun requestGrammar(): Unit
    fun requestIssue(): Unit
    fun requestTheory(): Unit
    fun requestNextPractice(): Unit
}
