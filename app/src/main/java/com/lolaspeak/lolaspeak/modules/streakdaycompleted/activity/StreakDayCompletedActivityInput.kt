package com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity

import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.util.List
interface StreakDayCompletedActivityInput {

    fun close(): Unit
    fun displayShareStreak(currentStreaksCount: Int): Unit
    fun displayStreakAward(reachedGoal: StreaksReachedGoal): Unit
    fun displayUserStreak(currentStreaksCount: Int, lastWeek: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit
}
