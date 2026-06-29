package com.lolaspeak.lolaspeak.modules.streakaward.interactor

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
class StreakAwardInteractor : StreakAwardInteractorInput {
    private var xi: ,
    private val presenter: StreakAwardPresenterInput
    private val streaksReachedGoal: StreaksReachedGoal
    private var streaksReachedGoalType: StreaksReachedGoalType
    fun StreakAwardInteractor(presenter: StreakAwardPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, streaksReachedGoal: StreaksReachedGoal): public {
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        streaksReachedGoal = streaksReachedGoal
        streaksReachedGoalType = StreaksReachedGoalType.FREEZES
    }
    fun initialize(): Unit {
        if (streaksReachedGoal != null) {
        streaksReachedGoalType = StreaksReachedGoalType.INSTANCE.parse(streaksReachedGoal.getType())
        presenter.presentStreakDay(streaksReachedGoal.getGoal())
        presenter.presentStarImage(!Intrinsics.areEqual(streaksReachedGoal.getType(), StreaksReachedGoalType.VIDEOS.toString()))
        presenter.presentGiftText(streaksReachedGoalType, streaksReachedGoal.getCount())
        val streakAwardPresenterInput: StreakAwardPresenterInput = presenter
        val streaksReachedGoalType: StreaksReachedGoalType = streaksReachedGoalType
        val count: Int = streaksReachedGoal.getCount()
        val id: Integer = streaksReachedGoal.getId()
        streakAwardPresenterInput.presentGiftImage(streaksReachedGoalType, count, id != null ? id.intValue() : -1)
        presenter.presentContinueButton(streaksReachedGoalType)
        return
        close()
    }
    fun requestContinue(): Unit {
        Integer id
        if (streaksReachedGoalType == StreaksReachedGoalType.ICONS) {
        val appIconSelectorHelper: AppIconSelectorHelper = AppIconSelectorHelper.INSTANCE
        val streaksReachedGoal: StreaksReachedGoal = streaksReachedGoal
        if (!appIconSelectorHelper.hasIcon((streaksReachedGoal == null || (id = streaksReachedGoal.getId()) == null) ? -1 : id.intValue())) {
        presenter.presentUpdateModal()
        return
        presenter.presentContinueBroadcast(streaksReachedGoalType)
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
}
