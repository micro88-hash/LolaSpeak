package com.lolaspeak.lolaspeak.modules.streakaward.presenter

import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import java.lang.ref.WeakReference
class StreakAwardPresenter : StreakAwardPresenterInput {
    private var xi: ,
    fun StreakAwardPresenter(activity: WeakReference<StreakAwardActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.close()
    }
    fun presentStreakDay(goal: Int): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayStreakDay(goal)
    }
    fun presentStarImage(visible: Boolean): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayStarImage(visible)
    }
    fun presentGiftText(type: StreaksReachedGoalType, count: Int): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayGiftText(type, count)
    }
    fun presentGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayGiftImage(type, count, iconId)
    }
    fun presentContinueButton(type: StreaksReachedGoalType): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayContinueButton(type)
    }
    fun presentContinueBroadcast(type: StreaksReachedGoalType): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayContinueBroadcast(type)
    }
    fun presentUpdateModal(): Unit {
        val streakAwardActivityInput: StreakAwardActivityInput = activity.get()
        if (streakAwardActivityInput != null) {
        streakAwardActivityInput.displayUpdateModal()
    }
}
