package com.lolaspeak.lolaspeak.modules.wordscollectiondata.router

import com.lolaspeak.lolaspeak.components.EmojiPickerModal
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import java.lang.ref.WeakReference
class WordsCollectionDataRouter : WordsCollectionDataRouterInput {
    private var xi: ,
    fun WordsCollectionDataRouter(activity: WeakReference<WordsCollectionDataActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsCollectionDataActivity: WordsCollectionDataActivity = activity.get()
        if (wordsCollectionDataActivity != null) {
        wordsCollectionDataActivity.finish()
    }
    fun openEmojiPicker(): Unit {
        val wordsCollectionDataActivity: WordsCollectionDataActivity = activity.get()
        if (wordsCollectionDataActivity != null) {
        EmojiPickerModal.INSTANCE.newInstance().show(wordsCollectionDataActivity.getSupportFragmentManager(), EmojiPickerModal.TAG)
    }
}
