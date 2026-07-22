package com.lolaspeak.lolaspeak.modules.grammardetails.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class GrammarDetailsRouter(
    private val activity: WeakReference<GrammarDetailsActivity>
) : GrammarDetailsRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        val grammarDetailsActivity = activity.get() ?: return
        val intent = Intent(grammarDetailsActivity, WordsCollectionListActivity::class.java)
        intent.putExtra(WordsCollectionListActivity.ACTIVITY_SOURCE_EXTRA, Source.GRAMMAR_DETAILS)
        launcher.launch(intent)
    }

    override fun openFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        val grammarDetailsActivity = activity.get() ?: return
        val intent = Intent(grammarDetailsActivity, FavoritesAddActivity::class.java)
        intent.putExtra(FavoritesAddActivity.PHRASE_TEXT_EXTRA, phraseText)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.BUDDY)
        intent.putExtra(FavoritesAddActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
        intent.putExtra(FavoritesAddActivity.WORDS_USER_PACK_ID_EXTRA, wordsUserPackId)
        grammarDetailsActivity.startActivity(intent)
    }
}
