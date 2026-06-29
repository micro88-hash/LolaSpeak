package com.lolaspeak.lolaspeak.modules.streakdaycompleted

import android.app.Application
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractor
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenter
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouter
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference
object StreakDayCompletedConfigurator {
    private var xi: ,
    private var streakDayCompletedRouter: StreakDayCompletedRouter
    private var streakDayCompletedPresenter: StreakDayCompletedPresenter
    private var application: Application
    fun getAchievementItem(activity: StreakDayCompletedActivity): StreakProgress {
        return (StreakProgress) activity.getIntent().getParcelableExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA)
    }
}
