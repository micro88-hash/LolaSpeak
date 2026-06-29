package com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter

import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivityInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.lang.ref.WeakReference
import java.util.List
class StreakDayCompletedPresenter : StreakDayCompletedPresenterInput {
    private var xi: ,
    fun StreakDayCompletedPresenter(activity: WeakReference<StreakDayCompletedActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val streakDayCompletedActivityInput: StreakDayCompletedActivityInput = activity.get()
        if (streakDayCompletedActivityInput != null) {
        streakDayCompletedActivityInput.close()
    }
    fun presentShareStreak(currentStreaksCount: Int): Unit {
        val streakDayCompletedActivityInput: StreakDayCompletedActivityInput = activity.get()
        if (streakDayCompletedActivityInput != null) {
        streakDayCompletedActivityInput.displayShareStreak(currentStreaksCount)
    }
    fun presentUserStreak(currentStreaksCount: Int, lastWeek: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit {
        val streakDayCompletedActivityInput: StreakDayCompletedActivityInput = activity.get()
        if (streakDayCompletedActivityInput != null) {
        streakDayCompletedActivityInput.displayUserStreak(currentStreaksCount, lastWeek, challengeStreaksDays, challengeStreaksProgress)
    }
    fun presentStreakAward(reachedGoal: StreaksReachedGoal): Unit {
        val streakDayCompletedActivityInput: StreakDayCompletedActivityInput = activity.get()
        if (streakDayCompletedActivityInput != null) {
        streakDayCompletedActivityInput.displayStreakAward(reachedGoal)
    }
}
