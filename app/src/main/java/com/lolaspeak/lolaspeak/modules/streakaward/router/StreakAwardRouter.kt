package com.lolaspeak.lolaspeak.modules.streakaward.router

import com.lolaspeak.lolaspeak.components.UpdateNeededModal
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import java.lang.ref.WeakReference

class StreakAwardRouter(
    private val activity: WeakReference<StreakAwardActivity>
) : StreakAwardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openUpdateModal() {
        val streakAwardActivity = activity.get()
        if (streakAwardActivity != null) {
            UpdateNeededModal.newInstance()
                .show(streakAwardActivity.supportFragmentManager, "UpdateNeededModal")
        }
    }
}
