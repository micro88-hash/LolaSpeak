package com.lolaspeak.lolaspeak.modules.halloffame.activity

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import java.util.List
interface HallOfFameActivityInput {

    fun close(): Unit
    fun displayAchievement(item: AchievementItem, isNew: Boolean): Unit
    fun displayAchievementsList(achievements: List<Parcelable>): Unit
    fun displayCourse(courseId: Int): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLordOfTime(lordOfTimeItems: List<AchievementItem>): Unit
    fun displayLoscarAwards(loscarAwardsItems: List<AchievementItem>): Unit
    fun displayPronunciationGuru(pronunciationGuruItems: List<AchievementItem>): Unit
    fun displaySpeakingMaster(speakingMasterItems: List<AchievementItem>): Unit
    fun displayStreakPower(streakPowerItems: List<AchievementItem>): Unit
}
