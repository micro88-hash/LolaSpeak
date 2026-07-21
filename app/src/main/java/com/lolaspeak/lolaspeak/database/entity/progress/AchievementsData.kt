package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class AchievementsData(
    @ColumnInfo("journey_progress")
    val journeyProgress: List<Achievement>,
    @ColumnInfo("lord_of_time")
    val lordOfTime: List<Achievement>,
    @ColumnInfo("loscar_award")
    val loscarAward: List<LoscarAwardItem>,
    @ColumnInfo("pronunciation_guru")
    val pronunciationGuru: List<Achievement>,
    @ColumnInfo("speaking_master")
    val speakingMaster: List<Achievement>,
    @ColumnInfo("streak_power")
    val streakPower: List<Achievement>
)
