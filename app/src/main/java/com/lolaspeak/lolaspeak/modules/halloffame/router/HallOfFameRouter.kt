package com.lolaspeak.lolaspeak.modules.halloffame.router

import android.content.Intent
import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity
import java.lang.ref.WeakReference
import java.util.List
class HallOfFameRouter : HallOfFameRouterInput {
    private var xi: ,
    fun HallOfFameRouter(activity: WeakReference<HallOfFameActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val hallOfFameActivity: HallOfFameActivity = activity.get()
        if (hallOfFameActivity != null) {
        hallOfFameActivity.finish()
    }
    fun openAchievementsList(achievementsList: List<Parcelable>): Unit {
        val hallOfFameActivity: HallOfFameActivity = activity.get()
        if (hallOfFameActivity != null) {
        val intent: Intent = Intent(hallOfFameActivity, (Class<?>) AchievementListActivity.class)
        intent.putExtra(AchievementListActivity.ACHIEVEMENTS_LIST_EXTRA, (Parcelable[]) achievementsList.toArray(Parcelable[0]))
        hallOfFameActivity.startActivity(intent)
    }
    fun openAchievement(item: AchievementItem, isNew: Boolean): Unit {
        val hallOfFameActivity: HallOfFameActivity = activity.get()
        if (hallOfFameActivity != null) {
        val intent: Intent = Intent(hallOfFameActivity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew)
        hallOfFameActivity.startActivity(intent)
    }
    fun openCourse(id: Int): Unit {
        val hallOfFameActivity: HallOfFameActivity = activity.get()
        if (hallOfFameActivity != null) {
        val intent: Intent = Intent(hallOfFameActivity, (Class<?>) EpisodesActivity.class)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id)
        hallOfFameActivity.startActivity(intent)
    }
}
