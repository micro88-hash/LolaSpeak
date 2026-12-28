package com.lolaspeak.lolaspeak.modules.unitcompleted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity
import java.lang.ref.WeakReference

class UnitCompletedRouter(
    private val activity: WeakReference<UnitCompletedActivity>
) : UnitCompletedRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

}
