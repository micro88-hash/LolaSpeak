package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router

import android.app.Activity
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity
import java.lang.ref.WeakReference

class GuidedSpeakingRewardRouter(
    private val activity: WeakReference<GuidedSpeakingRewardActivity>
) : GuidedSpeakingRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun closeAndTryAgain() {
        val intent = Intent()
        intent.putExtra(GuidedSpeakingRewardActivity.TRY_AGAIN_EXTRA, true)
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }
}
