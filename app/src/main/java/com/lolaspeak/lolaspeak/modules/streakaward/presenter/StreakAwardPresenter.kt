package com.lolaspeak.lolaspeak.modules.streakaward.presenter

import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import java.lang.ref.WeakReference

class StreakAwardPresenter(
    private val activity: WeakReference<StreakAwardActivityInput>
) : StreakAwardPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentStreakDay(goal: Int) {
        activity.get()?.displayStreakDay(goal)
    }

    override fun presentStarImage(visible: Boolean) {
        activity.get()?.displayStarImage(visible)
    }

    override fun presentGiftText(type: StreaksReachedGoalType, count: Int) {
        activity.get()?.displayGiftText(type, count)
    }

    override fun presentGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int) {
        activity.get()?.displayGiftImage(type, count, iconId)
    }

    override fun presentContinueButton(type: StreaksReachedGoalType) {
        activity.get()?.displayContinueButton(type)
    }

    override fun presentContinueBroadcast(type: StreaksReachedGoalType) {
        activity.get()?.displayContinueBroadcast(type)
    }

    override fun presentUpdateModal() {
        activity.get()?.displayUpdateModal()
    }
}
