package com.lolaspeak.lolaspeak.modules.wordsreward.presenter

import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import java.lang.ref.WeakReference
import java.util.List
class WordsRewardPresenter : WordsRewardPresenterInput {
    private var xi: ,
    fun WordsRewardPresenter(activity: WeakReference<WordsRewardActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.close()
    }
    fun presentScore(score: Int): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.displayScore(score)
    }
    fun stopProgressAudio(): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.playProgressCompletedAudio()
    }
    fun presentCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.displayCompletedWords(newLearned, completed)
    }
    fun presentInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.displayInProgressWords(newInProgress, inProgress)
    }
    fun presentShowTranslations(value: Boolean): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.displayShowTranslations(value)
    }
    fun presentActivityResult(completedIds: List<Integer>): Unit {
        val wordsRewardActivityInput: WordsRewardActivityInput = activity.get()
        if (wordsRewardActivityInput != null) {
        wordsRewardActivityInput.displayActivityResult(completedIds)
    }
}
