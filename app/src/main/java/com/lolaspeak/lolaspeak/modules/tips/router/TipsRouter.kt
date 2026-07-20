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

class TipsRouter(
    private val activity: WeakReference<TipsActivity>,
) : TipsRouterInput {

    override fun closeModule() {
        activity.get()?.finish()
    }

    override fun openIssueReportModal(tipId: Int, contentType: IssueReportSource) {
        val tipsActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            contentType,
            tipId,
            null,
            null,
            null,
            null,
            null,
            null,
        ).apply {
            setOnDismissListener(tipsActivity)
        }.show(tipsActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openFavoritesScreen(
        launcher: ActivityResultLauncher<Intent>,
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        tipId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        val tipsActivity = activity.get() ?: return
        val intent = Intent(tipsActivity, FavoritesAddActivity::class.java).apply {
            putExtra("PHRASE_ID_EXTRA", phraseId)
            putExtra("PHRASE_TEXT_EXTRA", phraseText)
            putExtra("PHRASE_TRANSLATION_EXTRA", phraseTranslation)
            putExtra("WORDS_ADDED_SOURCE_EXTRA", wordsAddedSource)
            putExtra("TIP_ID_EXTRA", tipId)
            putExtra("EPISODE_ID_EXTRA", episodeId)
            putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
            putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        }
        launcher.launch(intent)
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        val tipsActivity = activity.get() ?: return
        val intent = Intent(tipsActivity, WordsCollectionListActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        }
        launcher.launch(intent)
    }
}
