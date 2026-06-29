package com.lolaspeak.lolaspeak.modules.achievementlist

import android.app.Application
import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity
import com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractor
import com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenter
import com.lolaspeak.lolaspeak.modules.achievementlist.router.AchievementListRouter
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
object AchievementListConfigurator {
    private var xi: ,
    private var achievementListRouter: AchievementListRouter
    private var achievementListPresenter: AchievementListPresenter
    private var application: Application
    private var application2: Application
    fun getAchievements(activity: AchievementListActivity): List<Parcelable> {
        List<Parcelable> list
        val parcelableArrayExtra: Array<Parcelable> = activity.getIntent().getParcelableArrayExtra(AchievementListActivity.ACHIEVEMENTS_LIST_EXTRA)
        return (parcelableArrayExtra == null || (list = toList(parcelableArrayExtra)) == null) ? emptyList() : list
    }
}
