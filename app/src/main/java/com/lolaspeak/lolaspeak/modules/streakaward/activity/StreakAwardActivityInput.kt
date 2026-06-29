package com.lolaspeak.lolaspeak.modules.streakaward.activity

import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
interface StreakAwardActivityInput {

    fun close(): Unit
    fun displayContinueBroadcast(type: StreaksReachedGoalType): Unit
    fun displayContinueButton(type: StreaksReachedGoalType): Unit
    fun displayGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int): Unit
    fun displayGiftText(type: StreaksReachedGoalType, count: Int): Unit
    fun displayStarImage(visible: Boolean): Unit
    fun displayStreakDay(goal: Int): Unit
    fun displayUpdateModal(): Unit
}
