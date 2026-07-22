package com.lolaspeak.lolaspeak.modules.wordsreward.presenter

import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem

interface WordsRewardPresenterInput {

    fun close()
    fun presentScore(score: Int)
    fun stopProgressAudio()
    fun presentProgressCompletedAudio()
    fun presentCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>)
    fun presentInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>)
    fun presentShowTranslations(value: Boolean)
    fun presentActivityResult(completedIds: List<Int>)
}
