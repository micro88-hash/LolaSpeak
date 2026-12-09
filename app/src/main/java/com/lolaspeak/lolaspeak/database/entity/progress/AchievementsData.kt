package com.lolaspeak.lolaspeak.database.entity.progress


data class AchievementsData(
    val pronunciationGuru: List<Achievement>,
    val lordOfTime: List<Achievement>,
    val speakingMaster: List<Achievement>,
    val streakPower: List<Achievement>,
    val journeyProgress: List<Achievement>,
    val loscarAward: List<LoscarAwardItem>
)
