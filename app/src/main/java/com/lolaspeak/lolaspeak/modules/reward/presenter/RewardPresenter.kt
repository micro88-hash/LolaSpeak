package com.lolaspeak.lolaspeak.modules.reward.presenter

import android.app.Activity
import android.content.res.Resources
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.core.content.ContextCompat
import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import java.lang.ref.WeakReference
import kotlin.NoWhenBranchMatchedException
import kotlin.text.StringsKt
class RewardPresenter : RewardPresenterInput {
    private var k: ,
    private var mv: 3,
    private var iArr: Array<Int>
    fun RewardPresenter(activity: WeakReference<RewardActivityInput>): public {
        activity = activity
    }
    fun presentTitle(quality: Int, isOscarMode: Boolean): Unit {
        int i
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput == 0) {
        return
        val resources: Resources = ((Activity) rewardActivityInput).getResources()
        if (quality >= 80 && isOscarMode) {
        i = R.array.episode_info_oscar_success
        } else if (quality >= 80 && !isOscarMode) {
        i = R.array.episode_info_practice_success
        } else if (isOscarMode) {
        i = R.array.episode_info_oscar_failure
        } else {
        i = R.array.episode_info_practice_failure
        val stringArray: Array<String> = resources.getStringArray(i)
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)")
        val random: String = StringRandomizer.getRandom(stringArray)
        Intrinsics.checkNotNullExpressionValue(random, "getRandom(...)")
        rewardActivityInput.displayTitle(random)
    }
    fun presentDescription(quality: Int, episodesCount: Int, finishedEpisodesCount: Int, animationPositionX: Double, animationPositionY: Double): Unit {
        String string
        String string2
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput == 0) {
        return
        if (quality >= 80) {
        string = ((Activity) rewardActivityInput).getResources().getQuantityString(R.plurals.episode_reward_oscar_success_higlighted, episodesCount, Integer.valueOf(finishedEpisodesCount), Integer.valueOf(episodesCount))
        } else {
        string = ((Activity) rewardActivityInput).getResources().getString(R.string.episode_reward_oscar_failure_higlighted)
        val str: String = string
        Intrinsics.checkNotNull(str)
        if (quality >= 80) {
        string2 = ((Activity) rewardActivityInput).getResources().getString(R.string.episode_reward_oscar_success_description, str)
        } else {
        string2 = ((Activity) rewardActivityInput).getResources().getString(R.string.episode_reward_oscar_failure_description, str)
        Intrinsics.checkNotNull(string2)
        val str2: String = string2
        int indexOf$default = indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null)
        val length: Int = str.length() + indexOf$default
        val spannableString: SpannableString = SpannableString(str2)
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor((Activity) rewardActivityInput, R.color.interface_int01)), indexOf$default, length, 33)
        if (quality < 80) {
        rewardActivityInput.animateNegativeScript(spannableString)
        } else {
        if (episodesCount == 0) {
        return
        rewardActivityInput.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, true)
        rewardActivityInput.animatePositiveScript(spannableString, animationPositionX, animationPositionY)
    }
    fun presentModuleAsPracticeReward(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayModuleAsPracticeReward()
    }
    fun presentOscarProgress(episodesCount: Int, finishedEpisodesCount: Int): Unit {
        RewardActivityInput rewardActivityInput
        if (episodesCount == 0 || (rewardActivityInput = activity.get()) == null) {
        return
        rewardActivityInput.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, false)
    }
    fun presentQuality(quality: Int, isOscarMode: Boolean): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayQuality(quality, isOscarMode)
    }
    fun presentPronunciationScore(score: Int): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayPronunciationScore(score)
    }
    fun closeActivity(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.closeActivity()
    }
    fun presentTryAgain(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayTryAgain()
    }
    fun presentCongratulationVideo(): Unit {
        val obj: Any = activity.get()
        val activity: Activity = obj instanceof Activity ? (Activity) obj : null
        if (activity == null) {
        return
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        val string: String = activity.getResources().getString(R.string.episode_reward_congratulation_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        rewardActivityInput.displayTitle(string)
        val rewardActivityInput2: RewardActivityInput = activity.get()
        if (rewardActivityInput2 != null) {
        rewardActivityInput2.displayCongratulationVideo()
    }
    fun presentSmoothnessIntonationScreen(smoothness: Int, intonation: Int): Unit {
        val ceil: Int = (int) Math.ceil(smoothness / 25.0f)
        val ceil2: Int = (int) Math.ceil(intonation / 25.0f)
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displaySmoothnessIntonationScreen(ceil, ceil2)
    }
    fun presentPronunciationScoreScreen(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayPronunciationScoreScreen()
    }
    fun presentPlayExampleAudio(audio: SmoothnessIntonationAudio): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[audio.ordinal()]
        if (i == 1) {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayPlayingChoppyState()
        return
        return
        if (i == 2) {
        val rewardActivityInput2: RewardActivityInput = activity.get()
        if (rewardActivityInput2 != null) {
        rewardActivityInput2.displayPlayingFluentState()
        return
        return
        if (i == 3) {
        val rewardActivityInput3: RewardActivityInput = activity.get()
        if (rewardActivityInput3 != null) {
        rewardActivityInput3.displayPlayingMonotoneState()
        return
        return
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        val rewardActivityInput4: RewardActivityInput = activity.get()
        if (rewardActivityInput4 != null) {
        rewardActivityInput4.displayPlayingExpressiveState()
    }
    fun presentStopExampleAudio(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayStopExampleAudio()
    }
    fun presentUpdatedPronunciationScoreScreen(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayUpdatedPronunciationScoreScreen()
    }
    fun presentNewPronunciationScore(newScore: Int): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayNewPronunciationScore(newScore)
    }
    fun presentPronunciation(episodeId: Int): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.displayPronunciation(episodeId)
    }
    fun stopProgressAudio(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val rewardActivityInput: RewardActivityInput = activity.get()
        if (rewardActivityInput != null) {
        rewardActivityInput.playProgressCompletedAudio()
    }
}
