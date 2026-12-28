package com.lolaspeak.lolaspeak.modules.unitcompleted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity
import java.lang.ref.WeakReference

class UnitCompletedRouter(
    private val activity: WeakReference<UnitCompletedActivity>
) : UnitCompletedRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openShareAchievement(shareImage: String) {
        val unitCompletedActivity = activity.get() ?: return
        val intent = Intent(unitCompletedActivity, ShareImageActivity::class.java).apply {
            putExtra(ShareImageActivity.IMAGE_URL_EXTRA, shareImage)
        }
        unitCompletedActivity.startActivity(intent)
    }
}
