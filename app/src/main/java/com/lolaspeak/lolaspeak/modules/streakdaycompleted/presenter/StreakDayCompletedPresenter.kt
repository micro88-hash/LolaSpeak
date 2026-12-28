package com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter

import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivityInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.lang.ref.WeakReference

class StreakDayCompletedPresenter(
    private val activity: WeakReference<StreakDayCompletedActivityInput>
) : StreakDayCompletedPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentShareStreak(currentStreaksCount: Int) {
        activity.get()?.displayShareStreak(currentStreaksCount)
    }

    override fun presentUserStreak(
        currentStreaksCount: Int,
        lastWeek: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    ) {
        activity.get()?.displayUserStreak(
            currentStreaksCount,
            lastWeek,
            challengeStreaksDays,
            challengeStreaksProgress
        )
    }

    override fun presentStreakAward(reachedGoal: StreaksReachedGoal) {
        activity.get()?.displayStreakAward(reachedGoal)
    }
}
