package com.lolaspeak.lolaspeak.modules.achievement.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import java.lang.ref.WeakReference
class AchievementRouter : AchievementRouterInput {
    private var xi: ,
    fun AchievementRouter(activity: WeakReference<AchievementActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val achievementActivity: AchievementActivity = activity.get()
        if (achievementActivity != null) {
        achievementActivity.finish()
    }
    fun openShareAchievement(shareImage: String): Unit {
        val achievementActivity: AchievementActivity = activity.get()
        if (achievementActivity != null) {
        val intent: Intent = Intent(achievementActivity, (Class<?>) ShareImageActivity.class)
        intent.putExtra(ShareImageActivity.IMAGE_URL_EXTRA, shareImage)
        achievementActivity.startActivity(intent)
    }
}
