package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity
import java.lang.ref.WeakReference
class GuidedSpeakingRewardRouter : GuidedSpeakingRewardRouterInput {
    private var xi: ,
    fun GuidedSpeakingRewardRouter(activity: WeakReference<GuidedSpeakingRewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val guidedSpeakingRewardActivity: GuidedSpeakingRewardActivity = activity.get()
        if (guidedSpeakingRewardActivity != null) {
        guidedSpeakingRewardActivity.finish()
    }
    fun closeAndTryAgain(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("TRY_AGAIN_EXTRA", true)
        val guidedSpeakingRewardActivity: GuidedSpeakingRewardActivity = activity.get()
        if (guidedSpeakingRewardActivity != null) {
        guidedSpeakingRewardActivity.setResult(-1, intent)
        val guidedSpeakingRewardActivity2: GuidedSpeakingRewardActivity = activity.get()
        if (guidedSpeakingRewardActivity2 != null) {
        guidedSpeakingRewardActivity2.finish()
    }
}
