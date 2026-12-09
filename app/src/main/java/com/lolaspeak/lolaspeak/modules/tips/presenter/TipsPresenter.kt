package com.lolaspeak.lolaspeak.modules.tips.presenter

import android.app.Activity
import android.graphics.Color
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.view.View
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class TipsPresenter(
    private val activity: WeakReference<TipsActivityInput>,
) : TipsPresenterInput {

    private var lastText = ""

    override fun presentTipsCount(count: Int) {
        activity.get()?.displayTipsCount(count)
    }

    override fun presentVideo(src: String) {
        activity.get()?.displayVideo(src)
    }

    override fun presentProgress(idx: Int, progress: Int) {
        activity.get()?.displayProgress(idx, progress)
    }

    override fun presentTitle(title: String) {
        activity.get()?.displayTitle(title)
    }

    override fun play() {
        activity.get()?.play()
    }

    override fun pause() {
        activity.get()?.pause()
    }

    override fun closeModule() {
        activity.get()?.closeModule()
    }

    override fun presentState(state: PracticeState) {
        when (state) {
            PracticeState.PLAYING -> {
                activity.get()?.displayMicButtonState(View.GONE)
                activity.get()?.displayRecognitionProgressState(View.GONE)
            }
            PracticeState.PAUSED -> {
                activity.get()?.displayMicButtonState(View.GONE)
                activity.get()?.displayRecognitionProgressState(View.GONE)
            }
            PracticeState.WAITING_FOR_RECOGNITION -> {
                activity.get()?.displayMicButtonState(View.VISIBLE)
                activity.get()?.displayRecognitionProgressState(View.INVISIBLE)
            }
            PracticeState.RECOGNITION -> {
                activity.get()?.displayMicButtonState(View.GONE)
                activity.get()?.displayRecognitionProgressState(View.VISIBLE)
            }
        }
    }

    override fun hideSubtitles() {
        activity.get()?.displaySubtitleState(View.GONE)
        activity.get()?.displayTranslationState(View.GONE)
    }

    override fun presentSubtitles(
        segmentData: SegmentData?,
        subtitlesEnabled: Boolean,
        translationsEnabled: Boolean,
    ) {
        if (segmentData == null) {
            activity.get()?.displaySubtitleState(View.GONE)
            activity.get()?.displayTranslationState(View.GONE)
            return
        }

        val subtitleVisibility = if (
            segmentData.subtitlesSource.isEmpty() ||
            (!subtitlesEnabled && !segmentData.recognition)
        ) {
            View.GONE
        } else {
            View.VISIBLE
        }

        val translationVisibility = if (
            segmentData.subtitlesTarget.isEmpty() ||
            !translationsEnabled
        ) {
            View.GONE
        } else {
            View.VISIBLE
        }

        activity.get()?.displaySubtitleText(segmentData.subtitlesSource)
        activity.get()?.displaySubtitleState(subtitleVisibility)
        activity.get()?.displayTranslationText(segmentData.subtitlesTarget)
        activity.get()?.displayTranslationState(translationVisibility)
        presentFavoritesButtonState(true)

        if (segmentData.recognition) {
            activity.get()?.displaySubtitleStyles(
                Color.parseColor("#121212"),
                R.drawable.subtitles_background_white,
                R.drawable.ic_favorites_add_practice_black_24,
            )
        } else {
            activity.get()?.displaySubtitleStyles(
                Color.WHITE,
                R.drawable.subtitles_background_black,
                R.drawable.ic_favorites_add_practice_white_24,
            )
        }

        lastText = segmentData.subtitlesSource
    }

    override fun presentFavoritesButtonState(enabled: Boolean) {
        activity.get()?.displayFavoritesButtonState(enabled)
    }

    override fun presentFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        tipId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        activity.get()?.displayFavoritesScreen(
            phraseId,
            phraseText,
            phraseTranslation,
            wordsAddedSource,
            tipId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun presentSlowDownTooltip() {
        activity.get()?.displaySlowDownTooltip()
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun presentRecognitionProgress(progress: Float) {
        activity.get()?.displayRecognitionProgress(progress)
    }

    override fun presentRecognitionAnimation(isHear: Boolean) {
        activity.get()?.displayRecognitionAnimation(isHear)
    }

    override fun presentRecognitionPhrases(indices: List<WordIndex>) {
        val hostActivity = activity.get() as? Activity ?: return
        if (lastText.isEmpty()) {
            return
        }

        val spannableString = SpannableString(lastText)
        for (wordIndex in indices) {
            if (wordIndex.end > lastText.length) {
                return
            }
            spannableString.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(hostActivity, R.color.m_green)),
                wordIndex.start,
                wordIndex.end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
        }
        activity.get()?.displayRecognitionPhrases(spannableString)
    }

    override fun seekVideoTo(millis: Int) {
        activity.get()?.seekVideoTo(millis)
    }

    override fun presentRateState(playbackSpeed: TipsPlaybackSpeed) {
        activity.get()?.displayRateState(playbackSpeed)
    }

    override fun presentSettingsMenu(
        subtitles: Boolean,
        translations: Boolean,
        translationIsNeeded: Boolean,
    ) {
        activity.get()?.displaySettingsMenu(subtitles, translations, translationIsNeeded)
    }

    override fun congratulate() {
        activity.get()?.congratulate()
    }

    override fun presentLoaderState(showLoader: Boolean) {
        activity.get()?.displayLoaderState(showLoader)
    }

    override fun setSeekByTouchingScreenSides(enabled: Boolean) {
        activity.get()?.setSeekByTouchingScreenSides(enabled)
    }

    override fun presentTextToSpeech(word: String) {
        activity.get()?.textToSpeech(word)
    }

    override fun presentTextToSpeechEnabled(value: Boolean) {
        activity.get()?.setTextToSpeechEnabled(value)
    }

    override fun presentIssueReportModal(tipId: Int, contentType: IssueReportSource) {
        activity.get()?.displayIssueReportModal(tipId, contentType)
    }

    override fun presentPermissionsRequest() {
        activity.get()?.displayPermissionsRequest()
    }

    override fun presentSettingsButton(visible: Boolean) {
        activity.get()?.displaySettingsButton(visible)
    }

    override fun presentFavoritesButton(visible: Boolean) {
        activity.get()?.displayFavoritesButton(visible)
    }

    override fun setFinishedTipsCountResult(count: Int) {
        activity.get()?.setFinishedTipsCountResult(count)
    }

    override fun showNextVideoModal() {
        activity.get()?.showNextVideoModal()
    }

    override fun hideNextVideoModal() {
        activity.get()?.hideNextVideoModal()
    }

    override fun bindNextVideoModalData(nextVideo: TipsNextVideo) {
        activity.get()?.bindNextVideoModalData(nextVideo)
    }

    override fun startNextVideoTimer() {
        activity.get()?.startNextVideoTimer()
    }

    override fun stopNextVideoTimer() {
        activity.get()?.stopNextVideoTimer()
    }
}
