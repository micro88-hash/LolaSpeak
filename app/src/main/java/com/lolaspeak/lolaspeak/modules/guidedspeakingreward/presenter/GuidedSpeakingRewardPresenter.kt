package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
import java.lang.ref.WeakReference
class GuidedSpeakingRewardPresenter : GuidedSpeakingRewardPresenterInput {
    private var xi: ,
    fun GuidedSpeakingRewardPresenter(activity: WeakReference<GuidedSpeakingRewardActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val guidedSpeakingRewardActivityInput: GuidedSpeakingRewardActivityInput = activity.get()
        if (guidedSpeakingRewardActivityInput != null) {
        guidedSpeakingRewardActivityInput.close()
    }
    fun presentTryAgain(): Unit {
        val guidedSpeakingRewardActivityInput: GuidedSpeakingRewardActivityInput = activity.get()
        if (guidedSpeakingRewardActivityInput != null) {
        guidedSpeakingRewardActivityInput.displayTryAgain()
    }
    fun presentInitialData(phrasesCount: Int): Unit {
        val guidedSpeakingRewardActivityInput: GuidedSpeakingRewardActivityInput = activity.get()
        if (guidedSpeakingRewardActivityInput != null) {
        guidedSpeakingRewardActivityInput.displayInitialData(phrasesCount)
    }
    fun presentScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit {
        val guidedSpeakingRewardActivityInput: GuidedSpeakingRewardActivityInput = activity.get()
        if (guidedSpeakingRewardActivityInput != null) {
        guidedSpeakingRewardActivityInput.displayScore(score, phrasesCount, correctMeaning, correctGrammar)
    }
    fun stopProgressAudio(): Unit {
        val guidedSpeakingRewardActivityInput: GuidedSpeakingRewardActivityInput = activity.get()
        if (guidedSpeakingRewardActivityInput != null) {
        guidedSpeakingRewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val guidedSpeakingRewardActivityInput: GuidedSpeakingRewardActivityInput = activity.get()
        if (guidedSpeakingRewardActivityInput != null) {
        guidedSpeakingRewardActivityInput.playProgressCompletedAudio()
    }
}
