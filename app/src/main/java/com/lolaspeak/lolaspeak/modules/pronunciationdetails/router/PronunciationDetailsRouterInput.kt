package com.lolaspeak.lolaspeak.modules.pronunciationdetails.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher

interface PronunciationDetailsRouterInput {
    fun close()
    fun openSymbolWatchVideo(watchVideoId: Int)
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
}
