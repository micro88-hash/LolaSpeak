package com.lolaspeak.lolaspeak.modules.grammarreward.presenter

import android.app.Activity
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
import java.lang.ref.WeakReference

class GrammarRewardPresenter(
    private val activity: WeakReference<GrammarRewardActivityInput>
) : GrammarRewardPresenterInput {

    override fun presentTitle(quality: Int) {
        val rewardActivity = activity.get() ?: return
        val arrayRes = if (quality >= 80) {
            R.array.episode_info_practice_success
        } else {
            R.array.episode_info_practice_failure
        }
        val title = StringRandomizer.getRandom(
            (rewardActivity as Activity).resources.getStringArray(arrayRes)
        )
        rewardActivity.displayTitle(title)
    }

    override fun presentQuality(quality: Int) {
        activity.get()?.displayQuality(quality)
    }

    override fun presentButtons(nextPracticeAvailable: Boolean) {
        activity.get()?.displayButtons(nextPracticeAvailable)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentTryAgain() {
        activity.get()?.displayTryAgain()
    }

    override fun presentNextPractice() {
        activity.get()?.displayNextPractice()
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }
}
