package com.lolaspeak.lolaspeak.modules.halloffame.presenter

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import java.util.List
interface HallOfFamePresenterInput {

    fun close(): Unit
    fun presentAchievement(item: AchievementItem, isNew: Boolean): Unit
    fun presentAchievementsList(achievements: List<Parcelable>): Unit
    fun presentCourse(courseId: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLordOfTime(lordOfTimeItems: List<AchievementItem>): Unit
    fun presentLoscarAwards(loscarAwardsItems: List<AchievementItem>): Unit
    fun presentPronunciationGuru(pronunciationGuruItems: List<AchievementItem>): Unit
    fun presentSpeakingMaster(speakingMasterItems: List<AchievementItem>): Unit
    fun presentStreakPower(streakPowerItems: List<AchievementItem>): Unit
}
