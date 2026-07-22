package com.lolaspeak.lolaspeak.modules.halloffame.presenter

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

interface HallOfFamePresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentLoscarAwards(loscarAwardsItems: List<AchievementItem>)
    fun presentCourse(courseId: Int)
    fun presentAchievementsList(achievements: List<Parcelable>)
    fun presentLordOfTime(lordOfTimeItems: List<AchievementItem>)
    fun presentPronunciationGuru(pronunciationGuruItems: List<AchievementItem>)
    fun presentSpeakingMaster(speakingMasterItems: List<AchievementItem>)
    fun presentStreakPower(streakPowerItems: List<AchievementItem>)
    fun presentAchievement(item: AchievementItem, isNew: Boolean)
}
