package com.lolaspeak.lolaspeak.modules.review.presenter

import android.app.Activity
import android.content.res.Resources
import android.net.Uri
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.core.content.ContextCompat
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference
import java.util.List
class ReviewPresenter : ReviewPresenterInput {
    private var xi: ,
    fun ReviewPresenter(activity: WeakReference<ReviewActivityInput>): public {
        activity = activity
    }
    fun presentLoadingProgress(progress: Int): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        val i: Int = progress / 1000
        reviewActivityInput.displayLoadingProgress(progress, i + "%", getProgressDescription(i))
    }
    fun presentVideo(src: String, isNative: Boolean): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.displayVideo(Uri.parse(src), isNative)
    }
    fun presentProgress(progress: Int): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.displayProgress(progress)
    }
    fun play(): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.play()
    }
    fun pause(): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.pause()
    }
    fun seekTo(millis: Int): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.seekTo(millis)
    }
    fun close(): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.close()
    }
    fun presentSettingMenu(active: Boolean, translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.displaySettingMenu(active, translation, parentPhrases, translationIsNeeded)
    }
    fun presentSubtitles(subtitles: Subtitles): Unit {
        ReviewActivityInput reviewActivityInput
        if (subtitles == null || (reviewActivityInput = activity.get()) == null) {
        return
        reviewActivityInput.displaySubtitles(subtitles)
    }
    fun presentRecognitionPhrase(text: String, indices: List<WordIndex>): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput == 0) {
        return
        val spannableString: SpannableString = SpannableString(text)
        for (WordIndex wordIndex : indices) {
        if (wordIndex.getEnd() > text.length()) {
        return
        } else {
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor((Activity) reviewActivityInput, R.color.m_green)), wordIndex.getStart(), wordIndex.getEnd(), 33)
        reviewActivityInput.displayRecognitionPhrase(spannableString)
    }
    fun presentIssueReportModal(episodeId: Int): Unit {
        val reviewActivityInput: ReviewActivityInput = activity.get()
        if (reviewActivityInput != null) {
        reviewActivityInput.displayIssueReportModal(episodeId)
    }
    fun getProgressDescription(progress: Int): String {
        int i
        val obj: Any = (ReviewActivityInput) activity.get()
        if (obj == null) {
        return ""
        val resources: Resources = ((Activity) obj).getResources()
        if (progress < 25) {
        i = R.string.screen_practice_review_processing_label_0
        } else if (progress < 50) {
        i = R.string.screen_practice_review_processing_label_25
        } else if (progress < 75) {
        i = R.string.screen_practice_review_processing_label_50
        } else if (progress < 100) {
        i = R.string.screen_practice_review_processing_label_75
        } else {
        i = R.string.screen_practice_review_processing_label_100
        val string: String = resources.getString(i)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        return string
    }
}
