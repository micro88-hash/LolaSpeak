package com.lolaspeak.lolaspeak.modules.familyplanlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity
import java.lang.ref.WeakReference

class FamilyPlanListRouter(
    private val activity: WeakReference<FamilyPlanListActivity>
) : FamilyPlanListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openAddAccount() {
        val familyPlanListActivity = activity.get() ?: return
        familyPlanListActivity.startActivity(
            Intent(familyPlanListActivity, FamilyPlanAddActivity::class.java)
        )
    }
}
