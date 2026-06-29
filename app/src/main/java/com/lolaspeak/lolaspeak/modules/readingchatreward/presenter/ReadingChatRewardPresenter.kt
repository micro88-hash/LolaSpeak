package com.lolaspeak.lolaspeak.modules.readingchatreward.presenter

import android.app.Activity
import android.content.res.Resources
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import java.lang.ref.WeakReference
class ReadingChatRewardPresenter : ReadingChatRewardPresenterInput {
    private var xi: ,
    fun ReadingChatRewardPresenter(activity: WeakReference<ReadingChatRewardActivityInput>): public {
        activity = activity
    }
    fun presentTitle(quality: Int): Unit {
        int i
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput == 0) {
        return
        val resources: Resources = ((Activity) readingChatRewardActivityInput).getResources()
        if (quality >= 80) {
        i = R.array.episode_info_practice_success
        } else {
        i = R.array.episode_info_practice_failure
        val stringArray: Array<String> = resources.getStringArray(i)
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)")
        val random: String = StringRandomizer.getRandom(stringArray)
        Intrinsics.checkNotNullExpressionValue(random, "getRandom(...)")
        readingChatRewardActivityInput.displayTitle(random)
    }
    fun presentQuality(quality: Int): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayQuality(quality)
    }
    fun closeActivity(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.closeActivity()
    }
    fun presentTryAgain(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayTryAgain()
    }
    fun stopProgressAudio(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.playProgressCompletedAudio()
    }
    fun presentFiveStarRateModal(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayFiveStarRateModal()
    }
    fun presentFeedbackScreen(rate: Int, itemId: Int, containerId: Integer, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayFeedbackScreen(rate, itemId, containerId, feedbackKind, reasons)
    }
    fun presentGratitudeBanner(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayGratitudeBanner()
    }
    fun presentContinueButton(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayContinueButton()
    }
    fun presentRepeatWithGuidedSpeaking(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayRepeatWithGuidedSpeaking()
    }
    fun presentGuidedSpeakingButtons(): Unit {
        val readingChatRewardActivityInput: ReadingChatRewardActivityInput = activity.get()
        if (readingChatRewardActivityInput != null) {
        readingChatRewardActivityInput.displayGuidedSpeakingButtons()
    }
}
