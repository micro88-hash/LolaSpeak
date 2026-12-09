package com.lolaspeak.lolaspeak.modules.review.presenter

import android.app.Activity
import android.net.Uri
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Subtitles
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class ReviewPresenter(
    private val activity: WeakReference<ReviewActivityInput>
) : ReviewPresenterInput {

    override fun presentLoadingProgress(progress: Int) {
        val activityInput = activity.get() ?: return
        val percent = progress / 1000
        activityInput.displayLoadingProgress(
            progress,
            "$percent%",
            getProgressDescription(percent)
        )
    }

    override fun presentVideo(src: String, isNative: Boolean) {
        activity.get()?.displayVideo(Uri.parse(src), isNative)
    }

    override fun presentProgress(progress: Int) {
        activity.get()?.displayProgress(progress)
    }

    override fun play() {
        activity.get()?.play()
    }

    override fun pause() {
        activity.get()?.pause()
    }

    override fun seekTo(millis: Int) {
        activity.get()?.seekTo(millis)
    }

    override fun close() {
        activity.get()?.close()
    }

    override fun presentSettingMenu(
        active: Boolean,
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean
    ) {
        activity.get()?.displaySettingMenu(active, translation, parentPhrases, translationIsNeeded)
    }

    override fun presentSubtitles(subtitles: Subtitles?) {
        if (subtitles == null) {
            return
        }
        activity.get()?.displaySubtitles(subtitles)
    }

    override fun presentRecognitionPhrase(text: String, indices: List<WordIndex>) {
        val activityInput = activity.get() ?: return
        val spannable: Spannable = SpannableString(text)
        for (wordIndex in indices) {
            if (wordIndex.end > text.length) {
                return
            }
            spannable.setSpan(
                ForegroundColorSpan(
                    ContextCompat.getColor(activityInput as Activity, R.color.m_green)
                ),
                wordIndex.start,
                wordIndex.end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        activityInput.displayRecognitionPhrase(spannable)
    }

    override fun presentIssueReportModal(episodeId: Int) {
        activity.get()?.displayIssueReportModal(episodeId)
    }

    private fun getProgressDescription(progress: Int): String {
        val activityInput = activity.get() ?: return ""
        val resources = (activityInput as Activity).resources
        val resId = when {
            progress < 25 -> R.string.screen_practice_review_processing_label_0
            progress < 50 -> R.string.screen_practice_review_processing_label_25
            progress < 75 -> R.string.screen_practice_review_processing_label_50
            progress < 100 -> R.string.screen_practice_review_processing_label_75
            else -> R.string.screen_practice_review_processing_label_100
        }
        return resources.getString(resId)
    }
}
