package com.lolaspeak.lolaspeak.modules.achievement.presenter

import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import java.lang.ref.WeakReference
class AchievementPresenter : AchievementPresenterInput {
    private var xi: ,
    fun AchievementPresenter(activity: WeakReference<AchievementActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.close()
    }
    fun presentTitle(isNewAchievement: Boolean): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayTitle(isNewAchievement)
    }
    fun presentLogo(image: String): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayLogo(image)
    }
    fun presentLogo(resId: Int): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayLogo(resId)
    }
    fun presentKind(kind: AchievementKind): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayKind(kind)
    }
    fun presentLevel(level: Int): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayLevel(level)
    }
    fun presentCourseLogo(image: String): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayCourseLogo(image)
    }
    fun presentResult(kind: AchievementKind, totalAmount: Int): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayResult(kind, totalAmount)
    }
    fun presentResult(resId: Int): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.displayResult(resId)
    }
    fun shareAchievement(shareImage: String): Unit {
        val achievementActivityInput: AchievementActivityInput = activity.get()
        if (achievementActivityInput != null) {
        achievementActivityInput.shareAchievement(shareImage)
    }
}
