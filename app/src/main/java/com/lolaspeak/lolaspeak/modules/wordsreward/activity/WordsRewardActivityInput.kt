package com.lolaspeak.lolaspeak.modules.wordsreward.activity

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import java.util.List
interface WordsRewardActivityInput {

    fun close(): Unit
    fun displayActivityResult(completedIds: List<Integer>): Unit
    fun displayCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>): Unit
    fun displayInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>): Unit
    fun displayScore(score: Int): Unit
    fun displayShowTranslations(value: Boolean): Unit
    fun playProgressCompletedAudio(): Unit
    fun stopProgressAudio(): Unit
}
