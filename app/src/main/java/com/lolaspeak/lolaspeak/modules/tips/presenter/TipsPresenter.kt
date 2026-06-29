package com.lolaspeak.lolaspeak.modules.tips.presenter

import android.app.Activity
import android.graphics.Color
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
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
import java.util.List
import kotlin.NoWhenBranchMatchedException
class TipsPresenter : TipsPresenterInput {
    private var k: ,
    private var lastText: String
    private var mv: 3,
    private var iArr: Array<Int>
    fun TipsPresenter(activity: WeakReference<TipsActivityInput>): public {
        activity = activity
        lastText = ""
    }
    fun presentTipsCount(count: Int): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayTipsCount(count)
    }
    fun presentVideo(src: String): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayVideo(src)
    }
    fun presentProgress(idx: Int, progress: Int): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayProgress(idx, progress)
    }
    fun presentTitle(title: String): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayTitle(title)
    }
    fun play(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.play()
    }
    fun pause(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.pause()
    }
    fun closeModule(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.closeModule()
    }
    fun presentState(state: PracticeState): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i == 1) {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayMicButtonState(8)
        val tipsActivityInput2: TipsActivityInput = activity.get()
        if (tipsActivityInput2 != null) {
        tipsActivityInput2.displayRecognitionProgressState(8)
        return
        return
        if (i == 2) {
        val tipsActivityInput3: TipsActivityInput = activity.get()
        if (tipsActivityInput3 != null) {
        tipsActivityInput3.displayMicButtonState(8)
        val tipsActivityInput4: TipsActivityInput = activity.get()
        if (tipsActivityInput4 != null) {
        tipsActivityInput4.displayRecognitionProgressState(8)
        return
        return
        if (i == 3) {
        val tipsActivityInput5: TipsActivityInput = activity.get()
        if (tipsActivityInput5 != null) {
        tipsActivityInput5.displayMicButtonState(0)
        val tipsActivityInput6: TipsActivityInput = activity.get()
        if (tipsActivityInput6 != null) {
        tipsActivityInput6.displayRecognitionProgressState(4)
        return
        return
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        val tipsActivityInput7: TipsActivityInput = activity.get()
        if (tipsActivityInput7 != null) {
        tipsActivityInput7.displayMicButtonState(8)
        val tipsActivityInput8: TipsActivityInput = activity.get()
        if (tipsActivityInput8 != null) {
        tipsActivityInput8.displayRecognitionProgressState(0)
    }
    fun hideSubtitles(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displaySubtitleState(8)
        val tipsActivityInput2: TipsActivityInput = activity.get()
        if (tipsActivityInput2 != null) {
        tipsActivityInput2.displayTranslationState(8)
    }
    fun presentSubtitles(segmentData: SegmentData, subtitlesEnabled: Boolean, translationsEnabled: Boolean): Unit {
        val i: Int = 8
        if (segmentData == null) {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displaySubtitleState(8)
        val tipsActivityInput2: TipsActivityInput = activity.get()
        if (tipsActivityInput2 != null) {
        tipsActivityInput2.displayTranslationState(8)
        return
        return
        val i2: Int = (segmentData.getSubtitlesSource().length() != 0 && (subtitlesEnabled || segmentData.getRecognition())) ? 0 : 8
        if (segmentData.getSubtitlesTarget().length() != 0 && translationsEnabled) {
        i = 0
        val tipsActivityInput3: TipsActivityInput = activity.get()
        if (tipsActivityInput3 != null) {
        tipsActivityInput3.displaySubtitleText(segmentData.getSubtitlesSource())
        val tipsActivityInput4: TipsActivityInput = activity.get()
        if (tipsActivityInput4 != null) {
        tipsActivityInput4.displaySubtitleState(i2)
        val tipsActivityInput5: TipsActivityInput = activity.get()
        if (tipsActivityInput5 != null) {
        tipsActivityInput5.displayTranslationText(segmentData.getSubtitlesTarget())
        val tipsActivityInput6: TipsActivityInput = activity.get()
        if (tipsActivityInput6 != null) {
        tipsActivityInput6.displayTranslationState(i)
        presentFavoritesButtonState(true)
        if (segmentData.getRecognition()) {
        val tipsActivityInput7: TipsActivityInput = activity.get()
        if (tipsActivityInput7 != null) {
        tipsActivityInput7.displaySubtitleStyles(Color.parseColor("#121212"), R.drawable.subtitles_background_white, R.drawable.ic_favorites_add_practice_black_24)
        } else {
        val tipsActivityInput8: TipsActivityInput = activity.get()
        if (tipsActivityInput8 != null) {
        tipsActivityInput8.displaySubtitleStyles(-1, R.drawable.subtitles_background_black, R.drawable.ic_favorites_add_practice_white_24)
        lastText = segmentData.getSubtitlesSource()
    }
    fun presentFavoritesButtonState(enabled: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayFavoritesButtonState(enabled)
    }
    fun presentFavoritesScreen(phraseId: Int, phraseText: String, phraseTranslation: String, wordsAddedSource: FavoritesWordsAddedSource, tipId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayFavoritesScreen(phraseId, phraseText, phraseTranslation, wordsAddedSource, tipId, episodeId, wordsCollectionKind, wordsUserPackId)
    }
    fun presentSlowDownTooltip(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displaySlowDownTooltip()
    }
    fun presentWordsCollectionSelector(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayWordsCollectionSelector()
    }
    fun presentRecognitionProgress(progress: Float): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayRecognitionProgress(progress)
    }
    fun presentRecognitionAnimation(isHear: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayRecognitionAnimation(isHear)
    }
    fun presentRecognitionPhrases(indices: List<WordIndex>): Unit {
        val obj: Any = activity.get()
        val activity: Activity = obj instanceof Activity ? (Activity) obj : null
        if (activity == null || lastText.length() == 0) {
        return
        val spannableString: SpannableString = SpannableString(lastText)
        for (WordIndex wordIndex : indices) {
        if (wordIndex.getEnd() > lastText.length()) {
        return
        } else {
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(activity, R.color.m_green)), wordIndex.getStart(), wordIndex.getEnd(), 33)
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayRecognitionPhrases(spannableString)
    }
    fun seekVideoTo(millis: Int): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.seekVideoTo(millis)
    }
    fun presentRateState(playbackSpeed: TipsPlaybackSpeed): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayRateState(playbackSpeed)
    }
    fun presentSettingsMenu(subtitles: Boolean, translations: Boolean, translationIsNeeded: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displaySettingsMenu(subtitles, translations, translationIsNeeded)
    }
    fun congratulate(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.congratulate()
    }
    fun presentLoaderState(showLoader: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayLoaderState(showLoader)
    }
    fun setSeekByTouchingScreenSides(enabled: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.setSeekByTouchingScreenSides(enabled)
    }
    fun presentTextToSpeech(word: String): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.textToSpeech(word)
    }
    fun presentTextToSpeechEnabled(value: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.setTextToSpeechEnabled(value)
    }
    fun presentIssueReportModal(tipId: Int, contentType: IssueReportSource): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayIssueReportModal(tipId, contentType)
    }
    fun presentPermissionsRequest(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayPermissionsRequest()
    }
    fun presentSettingsButton(visible: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displaySettingsButton(visible)
    }
    fun presentFavoritesButton(visible: Boolean): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.displayFavoritesButton(visible)
    }
    fun setFinishedTipsCountResult(count: Int): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.setFinishedTipsCountResult(count)
    }
    fun showNextVideoModal(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.showNextVideoModal()
    }
    fun hideNextVideoModal(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.hideNextVideoModal()
    }
    fun bindNextVideoModalData(nextVideo: TipsNextVideo): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.bindNextVideoModalData(nextVideo)
    }
    fun startNextVideoTimer(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.startNextVideoTimer()
    }
    fun stopNextVideoTimer(): Unit {
        val tipsActivityInput: TipsActivityInput = activity.get()
        if (tipsActivityInput != null) {
        tipsActivityInput.stopNextVideoTimer()
    }
}
