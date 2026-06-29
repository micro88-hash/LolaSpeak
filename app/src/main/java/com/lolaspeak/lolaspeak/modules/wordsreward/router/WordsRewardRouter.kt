package com.lolaspeak.lolaspeak.modules.wordsreward.router

import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import java.lang.ref.WeakReference
class WordsRewardRouter : WordsRewardRouterInput {
    private var xi: ,
    fun WordsRewardRouter(activity: WeakReference<WordsRewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsRewardActivity: WordsRewardActivity = activity.get()
        if (wordsRewardActivity != null) {
        wordsRewardActivity.finish()
    }
}
