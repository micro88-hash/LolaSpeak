package com.lolaspeak.lolaspeak.modules.achievement.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import java.lang.ref.WeakReference

class AchievementRouter(
    private val activity: WeakReference<AchievementActivity>
) : AchievementRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openShareAchievement(shareImage: String) {
        val achievementActivity = activity.get()
        if (achievementActivity != null) {
            val intent = Intent(achievementActivity, ShareImageActivity::class.java)
            intent.putExtra(ShareImageActivity.IMAGE_URL_EXTRA, shareImage)
            achievementActivity.startActivity(intent)
        }
    }
}
