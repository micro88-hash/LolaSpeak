package com.lolaspeak.lolaspeak.modules.reward.presenter

import android.app.Activity
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import java.lang.ref.WeakReference
import kotlin.math.ceil

class RewardPresenter(
    private val activity: WeakReference<RewardActivityInput>
) : RewardPresenterInput {

    override fun presentTitle(quality: Int, isOscarMode: Boolean) {
        val activityInput = activity.get() ?: return
        val resources = (activityInput as Activity).resources
        val arrayRes = when {
            quality >= 80 && isOscarMode -> R.array.episode_info_oscar_success
            quality >= 80 && !isOscarMode -> R.array.episode_info_practice_success
            isOscarMode -> R.array.episode_info_oscar_failure
            else -> R.array.episode_info_practice_failure
        }
        val title = StringRandomizer.getRandom(resources.getStringArray(arrayRes))
        activityInput.displayTitle(title)
    }

    override fun presentDescription(
        quality: Int,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        animationPositionX: Double,
        animationPositionY: Double
    ) {
        val activityInput = activity.get() ?: return
        val resources = (activityInput as Activity).resources
        val highlighted = if (quality >= 80) {
            resources.getQuantityString(
                R.plurals.episode_reward_oscar_success_higlighted,
                episodesCount,
                finishedEpisodesCount,
                episodesCount
            )
        } else {
            resources.getString(R.string.episode_reward_oscar_failure_higlighted)
        }
        val description = if (quality >= 80) {
            resources.getString(R.string.episode_reward_oscar_success_description, highlighted)
        } else {
            resources.getString(R.string.episode_reward_oscar_failure_description, highlighted)
        }
        val start = description.indexOf(highlighted)
        val end = start + highlighted.length
        val spannable = SpannableString(description)
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(activityInput as Activity, R.color.interface_int01)),
            start,
            end,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        if (quality >= 80) {
            if (episodesCount == 0) {
                return
            }
            activityInput.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, true)
            activityInput.animatePositiveScript(spannable, animationPositionX, animationPositionY)
            return
        }
        activityInput.animateNegativeScript(spannable)
    }

    override fun presentModuleAsPracticeReward() {
        activity.get()?.displayModuleAsPracticeReward()
    }

    override fun presentOscarProgress(episodesCount: Int, finishedEpisodesCount: Int) {
        if (episodesCount == 0) {
            return
        }
        activity.get()?.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, false)
    }

    override fun presentQuality(quality: Int, isOscarMode: Boolean) {
        activity.get()?.displayQuality(quality, isOscarMode)
    }

    override fun presentPronunciationScore(score: Int) {
        activity.get()?.displayPronunciationScore(score)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentTryAgain() {
        activity.get()?.displayTryAgain()
    }

    override fun presentCongratulationVideo() {
        val activityInput = activity.get()
        val act = activityInput as? Activity ?: return
        activityInput.displayTitle(act.resources.getString(R.string.episode_reward_congratulation_title))
        activityInput.displayCongratulationVideo()
    }

    override fun presentSmoothnessIntonationScreen(smoothness: Int, intonation: Int) {
        val smoothnessLevel = ceil((smoothness.toFloat() / 25.0f).toDouble()).toFloat().toInt()
        val intonationLevel = ceil((intonation.toFloat() / 25.0f).toDouble()).toFloat().toInt()
        activity.get()?.displaySmoothnessIntonationScreen(smoothnessLevel, intonationLevel)
    }

    override fun presentPronunciationScoreScreen() {
        activity.get()?.displayPronunciationScoreScreen()
    }

    override fun presentPlayExampleAudio(audio: SmoothnessIntonationAudio) {
        when (audio) {
            SmoothnessIntonationAudio.CHOPPY -> activity.get()?.displayPlayingChoppyState()
            SmoothnessIntonationAudio.FLUENT -> activity.get()?.displayPlayingFluentState()
            SmoothnessIntonationAudio.MONOTONE -> activity.get()?.displayPlayingMonotoneState()
            SmoothnessIntonationAudio.EXPRESSIVE -> activity.get()?.displayPlayingExpressiveState()
        }
    }

    override fun presentStopExampleAudio() {
        activity.get()?.displayStopExampleAudio()
    }

    override fun presentUpdatedPronunciationScoreScreen() {
        activity.get()?.displayUpdatedPronunciationScoreScreen()
    }

    override fun presentNewPronunciationScore(newScore: Int) {
        activity.get()?.displayNewPronunciationScore(newScore)
    }

    override fun presentPronunciation(episodeId: Int) {
        activity.get()?.displayPronunciation(episodeId)
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }
}
