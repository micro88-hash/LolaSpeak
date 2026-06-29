package com.lolaspeak.lolaspeak.modules.firstlaunch.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import java.util.List
interface FirstLaunchRouterInput {

    fun openEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String, howId: Integer, userLevel: String): Unit
    fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, showExtendedTest: Boolean): Unit
    fun openTips(launcher: ActivityResultLauncher<Intent>, tips: List<TipData>): Unit
}
