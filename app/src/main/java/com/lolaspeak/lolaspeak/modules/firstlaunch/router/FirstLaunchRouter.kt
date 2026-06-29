package com.lolaspeak.lolaspeak.modules.firstlaunch.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
import java.util.List
class FirstLaunchRouter : FirstLaunchRouterInput {
    private var xi: ,
    fun FirstLaunchRouter(activity: WeakReference<FirstLaunchActivity>): public {
        activity = activity
    }
    fun openTips(launcher: ActivityResultLauncher<Intent>, tips: List<TipData>): Unit {
        val firstLaunchActivity: FirstLaunchActivity = activity.get()
        if (firstLaunchActivity != null) {
        val intent: Intent = Intent(firstLaunchActivity, (Class<?>) TipsActivity.class)
        intent.putExtra(TipsActivity.TIPS_DATA_EXTRA, TipsData(null, tips, null))
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.STRUGGLE_TIPS)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        intent.putExtra(TipsActivity.SHOW_SETTINGS_EXTRA, false)
        intent.putExtra(TipsActivity.SHOW_FAVORITES_EXTRA, false)
        launcher.launch(intent)
    }
    fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, showExtendedTest: Boolean): Unit {
        val firstLaunchActivity: FirstLaunchActivity = activity.get()
        if (firstLaunchActivity != null) {
        val intent: Intent = Intent(firstLaunchActivity, (Class<?>) LanguageTestActivity.class)
        intent.putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)
        intent.putExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, showExtendedTest)
        launcher.launch(intent)
    }
    fun openEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String, howId: Integer, userLevel: String): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) EstimatedResultsActivity.class)
        intent.putExtra(EstimatedResultsActivity.PRACTICE_GOAL_EXTRA, practiceGoal)
        intent.putExtra(EstimatedResultsActivity.ENGAGEMENT_RATE_EXTRA, engagementRate)
        intent.putExtra(EstimatedResultsActivity.AGE_EXTRA, ageTitle)
        intent.putExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA, userLevel)
        if (howId != null) {
        intent.putExtra(EstimatedResultsActivity.HOW_EXTRA, howId.intValue())
        val firstLaunchActivity: FirstLaunchActivity = activity.get()
        if (firstLaunchActivity != null) {
        firstLaunchActivity.startActivity(intent)
        val firstLaunchActivity2: FirstLaunchActivity = activity.get()
        if (firstLaunchActivity2 != null) {
        firstLaunchActivity2.finish()
    }
}
