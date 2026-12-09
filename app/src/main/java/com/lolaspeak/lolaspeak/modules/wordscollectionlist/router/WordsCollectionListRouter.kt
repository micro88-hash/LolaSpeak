package com.lolaspeak.lolaspeak.modules.wordscollectionlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class WordsCollectionListRouter(
    private val activity: WeakReference<WordsCollectionListActivity>
) : WordsCollectionListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openWordsCollectionAdd() {
        val wordsCollectionListActivity = activity.get() ?: return
        wordsCollectionListActivity.startActivity(
            Intent(wordsCollectionListActivity, WordsCollectionDataActivity::class.java)
        )
    }

    override fun openWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    ) {
        val wordsCollectionListActivity = activity.get() ?: return
        val intent = Intent(wordsCollectionListActivity, WordsListActivity::class.java)
        intent.putExtra(WordsListActivity.ACTIVITY_SOURCE_EXTRA, Source.WORDS_COLLECTIONS)
        intent.putExtra(WordsListActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
        intent.putExtra(WordsListActivity.PACK_ID_EXTRA, packId)
        intent.putExtra(WordsListActivity.PACK_TITLE_EXTRA, packTitle)
        intent.putExtra(WordsListActivity.PACK_ICON_EXTRA, packCover)
        intent.putExtra(WordsListActivity.PACK_EMOJI_EXTRA, packEmoji)
        intent.putExtra(WordsListActivity.DIFFICULTY_EXTRA, difficulty)
        intent.putExtra(WordsListActivity.WORDS_COUNT_EXTRA, wordsCount)
        wordsCollectionListActivity.startActivity(intent)
    }
}
