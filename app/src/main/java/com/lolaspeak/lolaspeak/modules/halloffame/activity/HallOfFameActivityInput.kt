package com.lolaspeak.lolaspeak.modules.halloffame.activity

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface HallOfFameActivityInput {
    fun close()
    fun displayLoaderState(visible: Boolean)
    fun displayLoscarAwards(loscarAwardsItems: List<AchievementItem>)
    fun displayCourse(courseId: Int)
    fun displayLordOfTime(lordOfTimeItems: List<AchievementItem>)
    fun displayPronunciationGuru(pronunciationGuruItems: List<AchievementItem>)
    fun displaySpeakingMaster(speakingMasterItems: List<AchievementItem>)
    fun displayStreakPower(streakPowerItems: List<AchievementItem>)
    fun displayAchievementsList(achievements: List<Parcelable>)
    fun displayAchievement(item: AchievementItem, isNew: Boolean)
}
