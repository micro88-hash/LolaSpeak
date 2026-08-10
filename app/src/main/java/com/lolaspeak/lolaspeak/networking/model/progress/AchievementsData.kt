package com.lolaspeak.lolaspeak.networking.model.progress

import com.google.gson.annotations.SerializedName

data class AchievementsData(
    @SerializedName("pronunciation_guru")
    val pronunciationGuru: List<Achievement>,
    @SerializedName("lord_of_time")
    val lordOfTime: List<Achievement>,
    @SerializedName("speaking_master")
    val speakingMaster: List<Achievement>,
    @SerializedName("streak_power")
    val streakPower: List<Achievement>,
    @SerializedName("journey_progress")
    val journeyProgress: List<Achievement>,
    @SerializedName("loscar_award")
    val loscarAward: List<LoscarAwardItem>
)
