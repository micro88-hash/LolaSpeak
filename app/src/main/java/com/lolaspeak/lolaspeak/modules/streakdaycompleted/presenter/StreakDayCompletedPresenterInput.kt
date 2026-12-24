package com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter

import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal

interface StreakDayCompletedPresenterInput {

    fun close()

    fun presentUserStreak(
        currentStreaksCount: Int,
        lastWeek: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    )

    fun presentStreakAward(reachedGoal: StreaksReachedGoal)
}
