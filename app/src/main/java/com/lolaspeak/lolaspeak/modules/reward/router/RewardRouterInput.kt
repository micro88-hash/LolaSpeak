package com.lolaspeak.lolaspeak.modules.reward.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
interface RewardRouterInput {

    fun close(): Unit
    fun closeAndTryAgain(): Unit
    fun openPronunciation(launcher: ActivityResultLauncher<Intent>, episodeId: Int): Unit
}
