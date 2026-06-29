package com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter

import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.util.List
interface StreakDayCompletedPresenterInput {

    fun close(): Unit
    fun presentShareStreak(currentStreaksCount: Int): Unit
    fun presentStreakAward(reachedGoal: StreaksReachedGoal): Unit
    fun presentUserStreak(currentStreaksCount: Int, lastWeek: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit
}
