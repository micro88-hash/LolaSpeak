package com.lolaspeak.lolaspeak.modules.wordsreward.activity

import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem

interface WordsRewardActivityInput {

    fun close()
    fun displayScore(score: Int)
    fun stopProgressAudio()
    fun playProgressCompletedAudio()
    fun displayCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>)
    fun displayInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>)
    fun displayShowTranslations(value: Boolean)
    fun displayActivityResult(completedIds: List<Int>)
}
