package com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter

import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
import java.lang.ref.WeakReference

class FreeSpeakingRewardPresenter(
    private val activity: WeakReference<FreeSpeakingRewardActivityInput>
) : FreeSpeakingRewardPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTryAgain() {
        activity.get()?.displayTryAgain()
    }

    override fun presentScores(score: Int, nativeness: Int, level: String) {
        activity.get()?.displayScores(score, nativeness, level)
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }

    override fun presentTasks(totalTasks: Int, completedTasks: Int) {
        activity.get()?.displayTasks(totalTasks, completedTasks)
    }

    override fun presentWordsSpoken(wordsSpoken: Int) {
        activity.get()?.displayWordsSpoken(wordsSpoken)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }
}
