package com.lolaspeak.lolaspeak.modules.reward.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class RewardRouter : RewardRouterInput {
    private var xi: ,
    fun RewardRouter(activity: WeakReference<RewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val rewardActivity: RewardActivity = activity.get()
        if (rewardActivity != null) {
        rewardActivity.finish()
    }
    fun closeAndTryAgain(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("TRY_AGAIN_EXTRA", true)
        val rewardActivity: RewardActivity = activity.get()
        if (rewardActivity != null) {
        rewardActivity.setResult(-1, intent)
        val rewardActivity2: RewardActivity = activity.get()
        if (rewardActivity2 != null) {
        rewardActivity2.finish()
    }
    fun openPronunciation(launcher: ActivityResultLauncher<Intent>, episodeId: Int): Unit {
        val rewardActivity: RewardActivity = activity.get()
        if (rewardActivity != null) {
        val intent: Intent = Intent(rewardActivity, (Class<?>) PronunciationActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.REWARD_SCREEN)
        launcher.launch(intent)
    }
}
