package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
import java.lang.ref.WeakReference

class GuidedSpeakingRewardPresenter(
    private val activity: WeakReference<GuidedSpeakingRewardActivityInput>
) : GuidedSpeakingRewardPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTryAgain() {
        activity.get()?.displayTryAgain()
    }

    override fun presentInitialData(phrasesCount: Int) {
        activity.get()?.displayInitialData(phrasesCount)
    }

    override fun presentScore(
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    ) {
        activity.get()?.displayScore(score, phrasesCount, correctMeaning, correctGrammar)
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }
}
