package com.lolaspeak.lolaspeak.modules.streakdaycompleted.router

import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
interface StreakDayCompletedRouterInput {

    fun close(): Unit
    fun openShareStreak(currentStreaksCount: Int): Unit
    fun openStreakAward(reachedGoal: StreaksReachedGoal): Unit
}
