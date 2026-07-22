package com.lolaspeak.lolaspeak.modules.streakaward.interactor

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class StreakAwardInteractor(
    private val presenter: StreakAwardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val streaksReachedGoal: StreaksReachedGoal?
) : StreakAwardInteractorInput {

    private var streaksReachedGoalType: StreaksReachedGoalType = StreaksReachedGoalType.FREEZES

    override fun initialize() {
        val streaksReachedGoal = this.streaksReachedGoal
        if (streaksReachedGoal != null) {
            streaksReachedGoalType = StreaksReachedGoalType.parse(streaksReachedGoal.type)
            presenter.presentStreakDay(streaksReachedGoal.goal)
            presenter.presentStarImage(
                streaksReachedGoal.type != StreaksReachedGoalType.VIDEOS.toString()
            )
            presenter.presentGiftText(streaksReachedGoalType, streaksReachedGoal.count)
            presenter.presentGiftImage(
                streaksReachedGoalType,
                streaksReachedGoal.count,
                streaksReachedGoal.id ?: -1
            )
            presenter.presentContinueButton(streaksReachedGoalType)
            return
        }
        close()
    }

    override fun requestContinue() {
        if (streaksReachedGoalType == StreaksReachedGoalType.ICONS) {
            val iconId = streaksReachedGoal?.id ?: -1
            if (!AppIconSelectorHelper.INSTANCE.hasIcon(iconId)) {
                presenter.presentUpdateModal()
                return
            }
        }
        presenter.presentContinueBroadcast(streaksReachedGoalType)
        close()
    }

    override fun close() {
        presenter.close()
    }
}
