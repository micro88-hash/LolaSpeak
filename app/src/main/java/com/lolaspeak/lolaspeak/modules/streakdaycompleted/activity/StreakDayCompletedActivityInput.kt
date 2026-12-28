package com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity

import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal

interface StreakDayCompletedActivityInput {

    fun close()

    fun displayShareStreak(currentStreaksCount: Int)

    fun displayUserStreak(
        currentStreaksCount: Int,
        lastWeek: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    )

    fun displayStreakAward(reachedGoal: StreaksReachedGoal)
}
