package com.lolaspeak.lolaspeak.modules.pronunciationdetails.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
interface PronunciationDetailsRouterInput {

    fun close(): Unit
    fun openSymbolWatchVideo(watchVideoId: Int): Unit
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit
}
