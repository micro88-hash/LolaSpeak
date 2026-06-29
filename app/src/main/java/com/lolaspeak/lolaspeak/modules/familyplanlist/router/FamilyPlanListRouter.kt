package com.lolaspeak.lolaspeak.modules.familyplanlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity
import java.lang.ref.WeakReference
class FamilyPlanListRouter : FamilyPlanListRouterInput {
    private var xi: ,
    fun FamilyPlanListRouter(activity: WeakReference<FamilyPlanListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val familyPlanListActivity: FamilyPlanListActivity = activity.get()
        if (familyPlanListActivity != null) {
        familyPlanListActivity.finish()
    }
    fun openAddAccount(): Unit {
        val familyPlanListActivity: FamilyPlanListActivity = activity.get()
        if (familyPlanListActivity != null) {
        familyPlanListActivity.startActivity(Intent(familyPlanListActivity, (Class<?>) FamilyPlanAddActivity.class))
    }
}
