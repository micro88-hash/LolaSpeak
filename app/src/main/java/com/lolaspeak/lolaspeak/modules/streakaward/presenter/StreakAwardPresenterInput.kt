package com.lolaspeak.lolaspeak.modules.streakaward.presenter

import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
interface StreakAwardPresenterInput {

    fun close(): Unit
    fun presentContinueBroadcast(type: StreaksReachedGoalType): Unit
    fun presentContinueButton(type: StreaksReachedGoalType): Unit
    fun presentGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int): Unit
    fun presentGiftText(type: StreaksReachedGoalType, count: Int): Unit
    fun presentStarImage(visible: Boolean): Unit
    fun presentStreakDay(goal: Int): Unit
    fun presentUpdateModal(): Unit
}
