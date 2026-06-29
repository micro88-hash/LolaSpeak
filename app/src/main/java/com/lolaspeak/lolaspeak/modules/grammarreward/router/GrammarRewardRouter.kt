package com.lolaspeak.lolaspeak.modules.grammarreward.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import java.lang.ref.WeakReference
class GrammarRewardRouter : GrammarRewardRouterInput {
    private var xi: ,
    fun GrammarRewardRouter(activity: WeakReference<GrammarRewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarRewardActivity: GrammarRewardActivity = activity.get()
        if (grammarRewardActivity != null) {
        grammarRewardActivity.finish()
    }
    fun closeAndTryAgain(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("TRY_AGAIN_EXTRA", true)
        val grammarRewardActivity: GrammarRewardActivity = activity.get()
        if (grammarRewardActivity != null) {
        grammarRewardActivity.setResult(-1, intent)
        val grammarRewardActivity2: GrammarRewardActivity = activity.get()
        if (grammarRewardActivity2 != null) {
        grammarRewardActivity2.finish()
    }
    fun closeAndNextPractice(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("NEXT_PRACTICE_EXTRA", true)
        val grammarRewardActivity: GrammarRewardActivity = activity.get()
        if (grammarRewardActivity != null) {
        grammarRewardActivity.setResult(-1, intent)
        val grammarRewardActivity2: GrammarRewardActivity = activity.get()
        if (grammarRewardActivity2 != null) {
        grammarRewardActivity2.finish()
    }
}
