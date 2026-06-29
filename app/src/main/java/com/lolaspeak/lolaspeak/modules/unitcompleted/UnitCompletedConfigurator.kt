package com.lolaspeak.lolaspeak.modules.unitcompleted

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity
import com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractor
import com.lolaspeak.lolaspeak.modules.unitcompleted.presenter.UnitCompletedPresenter
import com.lolaspeak.lolaspeak.modules.unitcompleted.router.UnitCompletedRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object UnitCompletedConfigurator {
    private var xi: ,
    private var unitCompletedRouter: UnitCompletedRouter
    private var unitCompletedPresenter: UnitCompletedPresenter
    private var application: Application
    fun getUnitNumber(activity: UnitCompletedActivity): Int {
        return activity.getIntent().getIntExtra(UnitCompletedActivity.UNIT_NUMBER_EXTRA, 0)
    }
    fun getShowSectionCompleted(activity: UnitCompletedActivity): Boolean {
        return activity.getIntent().getBooleanExtra(UnitCompletedActivity.SHOW_SECTION_COMPLETED_EXTRA, false)
    }
    fun getSectionNumber(activity: UnitCompletedActivity): Int {
        return activity.getIntent().getIntExtra(UnitCompletedActivity.SECTION_NUMBER_EXTRA, 0)
    }
    fun getSectionName(activity: UnitCompletedActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(UnitCompletedActivity.SECTION_NAME_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getSectionImage(activity: UnitCompletedActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(UnitCompletedActivity.SECTION_IMAGE_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getSectionLessons(activity: UnitCompletedActivity): Int {
        return activity.getIntent().getIntExtra(UnitCompletedActivity.SECTION_LESSONS_EXTRA, 0)
    }
}
