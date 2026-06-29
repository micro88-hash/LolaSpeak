package com.lolaspeak.lolaspeak.modules.familyplanadd.router

import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity
import java.lang.ref.WeakReference
class FamilyPlanAddRouter : FamilyPlanAddRouterInput {
    private var xi: ,
    fun FamilyPlanAddRouter(activity: WeakReference<FamilyPlanAddActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val familyPlanAddActivity: FamilyPlanAddActivity = activity.get()
        if (familyPlanAddActivity != null) {
        familyPlanAddActivity.finish()
    }
}
