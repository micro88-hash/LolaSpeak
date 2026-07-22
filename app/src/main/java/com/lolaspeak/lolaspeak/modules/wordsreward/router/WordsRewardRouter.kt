package com.lolaspeak.lolaspeak.modules.wordsreward.router

import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import java.lang.ref.WeakReference

class WordsRewardRouter(
    private val activity: WeakReference<WordsRewardActivity>
) : WordsRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
