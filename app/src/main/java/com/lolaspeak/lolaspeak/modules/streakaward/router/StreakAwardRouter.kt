package com.lolaspeak.lolaspeak.modules.streakaward.router

import com.lolaspeak.lolaspeak.components.UpdateNeededModal
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import java.lang.ref.WeakReference
class StreakAwardRouter : StreakAwardRouterInput {
    private var xi: ,
    fun StreakAwardRouter(activity: WeakReference<StreakAwardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val streakAwardActivity: StreakAwardActivity = activity.get()
        if (streakAwardActivity != null) {
        streakAwardActivity.finish()
    }
    fun openUpdateModal(): Unit {
        val streakAwardActivity: StreakAwardActivity = activity.get()
        if (streakAwardActivity != null) {
        UpdateNeededModal.INSTANCE.newInstance().show(streakAwardActivity.getSupportFragmentManager(), UpdateNeededModal.TAG)
    }
}
