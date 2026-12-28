package com.lolaspeak.lolaspeak.modules.achievement.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import java.lang.ref.WeakReference

class AchievementRouter(
    private val activity: WeakReference<AchievementActivity>
) : AchievementRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

}
