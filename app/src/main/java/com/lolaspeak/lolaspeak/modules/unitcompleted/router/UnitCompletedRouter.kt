package com.lolaspeak.lolaspeak.modules.unitcompleted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity
import java.lang.ref.WeakReference
class UnitCompletedRouter : UnitCompletedRouterInput {
    private var xi: ,
    fun UnitCompletedRouter(activity: WeakReference<UnitCompletedActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val unitCompletedActivity: UnitCompletedActivity = activity.get()
        if (unitCompletedActivity != null) {
        unitCompletedActivity.finish()
    }
    fun openShareAchievement(shareImage: String): Unit {
        val unitCompletedActivity: UnitCompletedActivity = activity.get()
        if (unitCompletedActivity != null) {
        val intent: Intent = Intent(unitCompletedActivity, (Class<?>) ShareImageActivity.class)
        intent.putExtra(ShareImageActivity.IMAGE_URL_EXTRA, shareImage)
        unitCompletedActivity.startActivity(intent)
    }
}
