package com.lolaspeak.lolaspeak.modules.wordscollectionlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class WordsCollectionListRouter : WordsCollectionListRouterInput {
    private var xi: ,
    fun WordsCollectionListRouter(activity: WeakReference<WordsCollectionListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsCollectionListActivity: WordsCollectionListActivity = activity.get()
        if (wordsCollectionListActivity != null) {
        wordsCollectionListActivity.finish()
    }
    fun openWordsCollectionAdd(): Unit {
        val wordsCollectionListActivity: WordsCollectionListActivity = activity.get()
        if (wordsCollectionListActivity != null) {
        wordsCollectionListActivity.startActivity(Intent(wordsCollectionListActivity, (Class<?>) WordsCollectionDataActivity.class))
    }
    fun openWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit {
        val wordsCollectionListActivity: WordsCollectionListActivity = activity.get()
        if (wordsCollectionListActivity != null) {
        val intent: Intent = Intent(wordsCollectionListActivity, (Class<?>) WordsListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS_COLLECTIONS)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("PACK_TITLE_EXTRA", packTitle)
        intent.putExtra(WordsListActivity.PACK_ICON_EXTRA, packCover)
        intent.putExtra("PACK_EMOJI_EXTRA", packEmoji)
        intent.putExtra("DIFFICULTY_EXTRA", difficulty)
        intent.putExtra("WORDS_COUNT_EXTRA", wordsCount)
        wordsCollectionListActivity.startActivity(intent)
    }
}
