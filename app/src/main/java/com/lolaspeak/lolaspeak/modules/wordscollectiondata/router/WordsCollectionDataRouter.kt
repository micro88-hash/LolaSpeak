package com.lolaspeak.lolaspeak.modules.wordscollectiondata.router

import com.lolaspeak.lolaspeak.components.EmojiPickerModal
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import java.lang.ref.WeakReference

class WordsCollectionDataRouter(
    private val activity: WeakReference<WordsCollectionDataActivity>
) : WordsCollectionDataRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openEmojiPicker() {
        val activity = activity.get()
        if (activity != null) {
            EmojiPickerModal.newInstance()
                .show(activity.supportFragmentManager, EmojiPickerModal.TAG)
        }
    }
}
