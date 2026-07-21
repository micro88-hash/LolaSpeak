package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class PracticeGoalRequest(
    @ColumnInfo("practice_goal")
    val practiceGoal: String
)
