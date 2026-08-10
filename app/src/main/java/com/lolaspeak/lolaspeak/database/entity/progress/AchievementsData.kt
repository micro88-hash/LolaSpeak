package com.lolaspeak.lolaspeak.database.entity.progress


data class AchievementsData(
    val journeyProgress: List<Achievement>,
    val lordOfTime: List<Achievement>,
    val loscarAward: List<LoscarAwardItem>,
    val pronunciationGuru: List<Achievement>,
    val speakingMaster: List<Achievement>,
    val streakPower: List<Achievement>
)
