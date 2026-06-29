package com.lolaspeak.lolaspeak.modules.grammarreward.presenter

import android.app.Activity
import android.content.res.Resources
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
import java.lang.ref.WeakReference
class GrammarRewardPresenter : GrammarRewardPresenterInput {
    private var xi: ,
    fun GrammarRewardPresenter(activity: WeakReference<GrammarRewardActivityInput>): public {
        activity = activity
    }
    fun presentTitle(quality: Int): Unit {
        int i
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput == 0) {
        return
        val resources: Resources = ((Activity) grammarRewardActivityInput).getResources()
        if (quality >= 80) {
        i = R.array.episode_info_practice_success
        } else {
        i = R.array.episode_info_practice_failure
        val stringArray: Array<String> = resources.getStringArray(i)
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)")
        val random: String = StringRandomizer.getRandom(stringArray)
        Intrinsics.checkNotNullExpressionValue(random, "getRandom(...)")
        grammarRewardActivityInput.displayTitle(random)
    }
    fun presentQuality(quality: Int): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.displayQuality(quality)
    }
    fun presentButtons(nextPracticeAvailable: Boolean): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.displayButtons(nextPracticeAvailable)
    }
    fun closeActivity(): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.closeActivity()
    }
    fun presentTryAgain(): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.displayTryAgain()
    }
    fun presentNextPractice(): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.displayNextPractice()
    }
    fun stopProgressAudio(): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val grammarRewardActivityInput: GrammarRewardActivityInput = activity.get()
        if (grammarRewardActivityInput != null) {
        grammarRewardActivityInput.playProgressCompletedAudio()
    }
}
