package com.lolaspeak.lolaspeak.modules.tips.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class TipsRouter : TipsRouterInput {
    private var xi: ,
    fun TipsRouter(activity: WeakReference<TipsActivity>): public {
        activity = activity
    }
    fun closeModule(): Unit {
        val tipsActivity: TipsActivity = activity.get()
        if (tipsActivity != null) {
        tipsActivity.finish()
    }
    fun openIssueReportModal(tipId: Int, contentType: IssueReportSource): Unit {
        val tipsActivity: TipsActivity = activity.get()
        if (tipsActivity != null) {
        FeedbackFragment newInstance$default = FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, contentType, Integer.valueOf(tipId), null, null, null, null, null, null, 4046, null)
        newInstance$default.setOnDismissListener(tipsActivity)
        newInstance$default.show(tipsActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openFavoritesScreen(launcher: ActivityResultLauncher<Intent>, phraseId: Int, phraseText: String, phraseTranslation: String, wordsAddedSource: FavoritesWordsAddedSource, tipId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val tipsActivity: TipsActivity = activity.get()
        if (tipsActivity != null) {
        val intent: Intent = Intent(tipsActivity, (Class<?>) FavoritesAddActivity.class)
        intent.putExtra("PHRASE_ID_EXTRA", phraseId)
        intent.putExtra("PHRASE_TEXT_EXTRA", phraseText)
        intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, phraseTranslation)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource)
        intent.putExtra("TIP_ID_EXTRA", tipId)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        launcher.launch(intent)
    }
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit {
        val tipsActivity: TipsActivity = activity.get()
        if (tipsActivity != null) {
        val intent: Intent = Intent(tipsActivity, (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        launcher.launch(intent)
    }
}
