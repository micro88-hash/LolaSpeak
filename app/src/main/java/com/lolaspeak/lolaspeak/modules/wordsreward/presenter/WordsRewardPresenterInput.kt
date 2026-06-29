package com.lolaspeak.lolaspeak.modules.wordsreward.presenter

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import java.util.List
interface WordsRewardPresenterInput {

    fun close(): Unit
    fun presentActivityResult(completedIds: List<Integer>): Unit
    fun presentCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>): Unit
    fun presentInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentScore(score: Int): Unit
    fun presentShowTranslations(value: Boolean): Unit
    fun stopProgressAudio(): Unit
}
