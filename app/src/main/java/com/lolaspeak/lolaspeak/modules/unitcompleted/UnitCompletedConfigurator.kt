package com.lolaspeak.lolaspeak.modules.unitcompleted

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity
import com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractor
import com.lolaspeak.lolaspeak.modules.unitcompleted.presenter.UnitCompletedPresenter
import com.lolaspeak.lolaspeak.modules.unitcompleted.router.UnitCompletedRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object UnitCompletedConfigurator {

    fun configure(activity: UnitCompletedActivity) {
        val unitCompletedRouter = UnitCompletedRouter(WeakReference(activity))
        val unitCompletedPresenter = UnitCompletedPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            UnitCompletedInteractor(
                unitCompletedPresenter,
                ProfileNetworking(NetworkApi.INSTANCE.service),
                LeaderboardNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                getUnitNumber(activity),
                getShowSectionCompleted(activity),
                getSectionNumber(activity),
                getSectionName(activity),
                getSectionImage(activity),
                getSectionLessons(activity)
            ),
            unitCompletedRouter
        )
    }

    private fun getUnitNumber(activity: UnitCompletedActivity): Int {
        return activity.intent.getIntExtra(UnitCompletedActivity.UNIT_NUMBER_EXTRA, 0)
    }

    private fun getShowSectionCompleted(activity: UnitCompletedActivity): Boolean {
        return activity.intent.getBooleanExtra(UnitCompletedActivity.SHOW_SECTION_COMPLETED_EXTRA, false)
    }

    private fun getSectionNumber(activity: UnitCompletedActivity): Int {
        return activity.intent.getIntExtra(UnitCompletedActivity.SECTION_NUMBER_EXTRA, 0)
    }

    private fun getSectionName(activity: UnitCompletedActivity): String {
        return activity.intent.getStringExtra(UnitCompletedActivity.SECTION_NAME_EXTRA) ?: ""
    }

    private fun getSectionImage(activity: UnitCompletedActivity): String {
        return activity.intent.getStringExtra(UnitCompletedActivity.SECTION_IMAGE_EXTRA) ?: ""
    }

    private fun getSectionLessons(activity: UnitCompletedActivity): Int {
        return activity.intent.getIntExtra(UnitCompletedActivity.SECTION_LESSONS_EXTRA, 0)
    }
}
