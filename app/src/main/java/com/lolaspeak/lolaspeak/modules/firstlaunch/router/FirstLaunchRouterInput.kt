package com.lolaspeak.lolaspeak.modules.firstlaunch.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

interface FirstLaunchRouterInput {

    fun openTips(launcher: ActivityResultLauncher<Intent>, tips: List<TipData>)
    fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, showExtendedTest: Boolean)
    fun openEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String?, howId: Int?, userLevel: String)
}
