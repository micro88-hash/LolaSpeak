package com.lolaspeak.lolaspeak.modules.halloffame.presenter

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
import java.lang.ref.WeakReference
import java.util.List
class HallOfFamePresenter : HallOfFamePresenterInput {
    private var xi: ,
    fun HallOfFamePresenter(activity: WeakReference<HallOfFameActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayLoaderState(visible)
    }
    fun presentLoscarAwards(loscarAwardsItems: List<AchievementItem>): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayLoscarAwards(loscarAwardsItems)
    }
    fun presentCourse(courseId: Int): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayCourse(courseId)
    }
    fun presentAchievementsList(achievements: List<Parcelable>): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayAchievementsList(achievements)
    }
    fun presentLordOfTime(lordOfTimeItems: List<AchievementItem>): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayLordOfTime(lordOfTimeItems)
    }
    fun presentPronunciationGuru(pronunciationGuruItems: List<AchievementItem>): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayPronunciationGuru(pronunciationGuruItems)
    }
    fun presentSpeakingMaster(speakingMasterItems: List<AchievementItem>): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displaySpeakingMaster(speakingMasterItems)
    }
    fun presentStreakPower(streakPowerItems: List<AchievementItem>): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayStreakPower(streakPowerItems)
    }
    fun presentAchievement(item: AchievementItem, isNew: Boolean): Unit {
        val hallOfFameActivityInput: HallOfFameActivityInput = activity.get()
        if (hallOfFameActivityInput != null) {
        hallOfFameActivityInput.displayAchievement(item, isNew)
    }
}
