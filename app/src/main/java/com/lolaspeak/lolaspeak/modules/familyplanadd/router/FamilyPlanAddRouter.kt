package com.lolaspeak.lolaspeak.modules.familyplanadd.router

import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity
import java.lang.ref.WeakReference

class FamilyPlanAddRouter(
    private val activity: WeakReference<FamilyPlanAddActivity>
) : FamilyPlanAddRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
