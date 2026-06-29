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
class GrammarDetailsRouter : GrammarDetailsRouterInput {
    private var xi: ,
    fun GrammarDetailsRouter(activity: WeakReference<GrammarDetailsActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarDetailsActivity: GrammarDetailsActivity = activity.get()
        if (grammarDetailsActivity != null) {
        grammarDetailsActivity.finish()
    }
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit {
        val grammarDetailsActivity: GrammarDetailsActivity = activity.get()
        if (grammarDetailsActivity != null) {
        val intent: Intent = Intent(grammarDetailsActivity, (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GRAMMAR_DETAILS)
        launcher.launch(intent)
    }
    fun openFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val grammarDetailsActivity: GrammarDetailsActivity = activity.get()
        if (grammarDetailsActivity != null) {
        val intent: Intent = Intent(grammarDetailsActivity, (Class<?>) FavoritesAddActivity.class)
        intent.putExtra("PHRASE_TEXT_EXTRA", phraseText)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.BUDDY)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        grammarDetailsActivity.startActivity(intent)
    }
}
