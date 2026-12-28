package com.lolaspeak.lolaspeak.modules.streakdaycompleted.router

import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal

interface StreakDayCompletedRouterInput {

    fun close()

    fun openStreakAward(reachedGoal: StreaksReachedGoal)
}
