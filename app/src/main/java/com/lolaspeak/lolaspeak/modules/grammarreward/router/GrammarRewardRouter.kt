package com.lolaspeak.lolaspeak.modules.grammarreward.router

import android.app.Activity
import android.content.Intent
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import java.lang.ref.WeakReference

class GrammarRewardRouter(
    private val activity: WeakReference<GrammarRewardActivity>
) : GrammarRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun closeAndTryAgain() {
        val intent = Intent().putExtra(GrammarRewardActivity.TRY_AGAIN_EXTRA, true)
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }

    override fun closeAndNextPractice() {
        val intent = Intent().putExtra(GrammarRewardActivity.NEXT_PRACTICE_EXTRA, true)
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }
}
