package com.lolaspeak.lolaspeak.modules.pronunciationdetails.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class PronunciationDetailsRouter : PronunciationDetailsRouterInput {
    private var xi: ,
    fun PronunciationDetailsRouter(activity: WeakReference<PronunciationDetailsActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val pronunciationDetailsActivity: PronunciationDetailsActivity = activity.get()
        if (pronunciationDetailsActivity != null) {
        pronunciationDetailsActivity.finish()
    }
    fun openSymbolWatchVideo(watchVideoId: Int): Unit {
        val pronunciationDetailsActivity: PronunciationDetailsActivity = activity.get()
        if (pronunciationDetailsActivity != null) {
        val intent: Intent = Intent(pronunciationDetailsActivity, (Class<?>) TipsActivity.class)
        intent.putExtra("TIP_ID_EXTRA", watchVideoId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION_DETAILS)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        pronunciationDetailsActivity.startActivity(intent)
    }
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit {
        val pronunciationDetailsActivity: PronunciationDetailsActivity = activity.get()
        if (pronunciationDetailsActivity != null) {
        val intent: Intent = Intent(pronunciationDetailsActivity, (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION_DETAILS)
        launcher.launch(intent)
    }
}
