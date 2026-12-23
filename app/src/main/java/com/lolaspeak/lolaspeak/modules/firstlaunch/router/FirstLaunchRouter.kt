package com.lolaspeak.lolaspeak.modules.firstlaunch.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.levelcheck.LevelCheckActivity
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class FirstLaunchRouter(
    private val activity: WeakReference<FirstLaunchActivity>
) : FirstLaunchRouterInput {

    override fun openTips(launcher: ActivityResultLauncher<Intent>, tips: List<TipData>) {
        activity.get()?.let { firstLaunchActivity ->
            val intent = Intent(firstLaunchActivity, TipsActivity::class.java)
            intent.putExtra(TipsActivity.TIPS_DATA_EXTRA, TipsData(episodeName = null, tips = tips, nextVideo = null))
            intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.STRUGGLE_TIPS)
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
            intent.putExtra(TipsActivity.SHOW_SETTINGS_EXTRA, false)
            intent.putExtra(TipsActivity.SHOW_FAVORITES_EXTRA, false)
            launcher.launch(intent)
        }
    }

    override fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, showExtendedTest: Boolean) {
        activity.get()?.let { firstLaunchActivity ->
            val intent = Intent(firstLaunchActivity, LanguageTestActivity::class.java)
            intent.putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)
            intent.putExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, showExtendedTest)
            launcher.launch(intent)
        }
    }

    override fun openEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String?, howId: Int?, userLevel: String) {
        // the level check ("Welcome! Let's confirm your level") comes first and passes these extras on
        val intent = Intent(activity.get(), LevelCheckActivity::class.java)
        intent.putExtra(EstimatedResultsActivity.PRACTICE_GOAL_EXTRA, practiceGoal)
        intent.putExtra(EstimatedResultsActivity.ENGAGEMENT_RATE_EXTRA, engagementRate)
        intent.putExtra(EstimatedResultsActivity.AGE_EXTRA, ageTitle)
        intent.putExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA, userLevel)
        if (howId != null) {
            intent.putExtra(EstimatedResultsActivity.HOW_EXTRA, howId)
        }
        activity.get()?.startActivity(intent)
        activity.get()?.finish()
    }
}
