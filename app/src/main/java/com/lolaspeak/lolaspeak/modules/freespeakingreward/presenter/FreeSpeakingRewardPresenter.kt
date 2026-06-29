package com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter

import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
import java.lang.ref.WeakReference
class FreeSpeakingRewardPresenter : FreeSpeakingRewardPresenterInput {
    private var xi: ,
    fun FreeSpeakingRewardPresenter(activity: WeakReference<FreeSpeakingRewardActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.close()
    }
    fun presentTryAgain(): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.displayTryAgain()
    }
    fun presentScores(score: Int, nativeness: Int, level: String): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.displayScores(score, nativeness, level)
    }
    fun stopProgressAudio(): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.playProgressCompletedAudio()
    }
    fun presentTasks(totalTasks: Int, completedTasks: Int): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.displayTasks(totalTasks, completedTasks)
    }
    fun presentWordsSpoken(wordsSpoken: Int): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.displayWordsSpoken(wordsSpoken)
    }
    fun presentPaywall(): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val freeSpeakingRewardActivityInput: FreeSpeakingRewardActivityInput = activity.get()
        if (freeSpeakingRewardActivityInput != null) {
        freeSpeakingRewardActivityInput.displayWinbackOffer()
    }
}
