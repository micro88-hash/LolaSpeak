package com.lolaspeak.lolaspeak.modules.pronunciation.presenter

import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.List
import kotlin.NoWhenBranchMatchedException
class PronunciationPresenter : PronunciationPresenterInput {
    private var k: ,
    private var mv: 3,
    private var iArr: Array<Int>
    fun PronunciationPresenter(activity: WeakReference<PronunciationActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.close()
    }
    fun presentState(state: PronunciationState): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i == 1) {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayInitialState()
        return
        return
        if (i == 2) {
        val pronunciationActivityInput2: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput2 != null) {
        pronunciationActivityInput2.displayStoppedState()
        return
        return
        if (i == 3) {
        val pronunciationActivityInput3: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput3 != null) {
        pronunciationActivityInput3.displayRecordingState()
        return
        return
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        val pronunciationActivityInput4: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput4 != null) {
        pronunciationActivityInput4.displayRecognitionState()
    }
    fun presentRecognitionResult(recognitionResult: ProcessedPronunciationResult): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayRecognitionResult(recognitionResult)
    }
    fun presentPhrases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayPhases(phrases, translationsEnabled)
    }
    fun stopNativeSpeakerPlayer(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.stopNativeSpeakerPlayer()
    }
    fun presentScoreResult(score: Int, previousScore: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayScoreResult(score, previousScore)
    }
    fun presentUserIsSpeaking(value: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayUserIsSpeaking(value)
    }
    fun presentUserSpeechAmplitude(value: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayUserSpeechAmplitude(value)
    }
    fun presentReplayButtonPlay(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayReplayButtonPlay()
        val pronunciationActivityInput2: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput2 != null) {
        pronunciationActivityInput2.hideReplayButtonStop()
    }
    fun presentReplayButtonStop(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayReplayButtonStop()
        val pronunciationActivityInput2: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput2 != null) {
        pronunciationActivityInput2.hideReplayButtonPlay()
    }
    fun hideReplayButton(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.hideReplayButtonPlay()
        val pronunciationActivityInput2: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput2 != null) {
        pronunciationActivityInput2.hideReplayButtonStop()
    }
    fun showLoader(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.showLoader()
    }
    fun hideLoader(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.hideLoader()
    }
    fun setPronunciationCardSoundsEnabled(enabled: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.setPronunciationCardSoundsEnabled(enabled)
    }
    fun setActivityResult(pronunciationScore: Int, completedCount: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.setActivityResult(pronunciationScore, completedCount)
    }
    fun presentScrollProgress(progress: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayScrollProgress(progress)
    }
    fun presentNextPhrase(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayNextPhrase()
    }
    fun presentPrevPhrase(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayPrevPhrase()
    }
    fun presentNextButtonText(isLast: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayNextButtonText(isLast)
    }
    fun presentBottomButtons(isFirst: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayBottomButtons(isFirst)
    }
    fun releaseResources(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.releaseResources()
    }
    fun presentTextToSpeech(word: String): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.textToSpeech(word)
    }
    fun presentCongratulation(progressDelta: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayCongratulation(progressDelta)
    }
    fun presentIssueReportModal(phraseId: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayIssueReportModal(phraseId)
    }
    fun presentDifficulty(isBeginnerModel: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayDifficulty(isBeginnerModel)
    }
    fun presentTooDifficultWizard(visible: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayTooDifficultWizard(visible)
    }
    fun presentDetailsButton(visible: Boolean, active: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayDetailsButton(visible, active)
    }
    fun presentPronunciationDetails(phraseText: String, phraseId: Int, phraseTranscription: String, pronunciationResults: List<Float>, sensitivity: Int, transcriptionElements: ArrayList<TranscriptionElement>): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayPronunciationDetails(phraseText, phraseId, phraseTranscription, pronunciationResults, sensitivity, transcriptionElements)
    }
    fun stopCongratulation(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.stopCongratulation()
    }
    fun presentRecognitionPhrase(phrase: String, indices: List<WordIndex>): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayRecognitionPhrase(phrase, indices)
    }
    fun presentFavoritesAdd(phraseId: Int, phraseText: String, translation: String, wordsAddedSource: FavoritesWordsAddedSource, packId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayFavoritesAdd(phraseId, phraseText, translation, wordsAddedSource, packId, episodeId, wordsCollectionKind, wordsUserPackId)
    }
    fun presentWordsCollectionSelector(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayWordsCollectionSelector()
    }
    fun stopVideo(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.stopVideo()
    }
    fun playVideo(coverVideo: String): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.playVideo(coverVideo)
    }
    fun playLocalVideo(index: Int): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.playLocalVideo(index)
    }
    fun presentTapAndSpeakTooltip(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayTapAndSpeakTooltip()
    }
    fun presentFirstResultTooltips(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayFirstResultTooltips()
    }
    fun presentSecondPhraseTooltips(translationsEnabled: Boolean): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displaySecondPhraseTooltips(translationsEnabled)
    }
    fun presentReplayButtonTooltip(): Unit {
        val pronunciationActivityInput: PronunciationActivityInput = activity.get()
        if (pronunciationActivityInput != null) {
        pronunciationActivityInput.displayReplayButtonTooltip()
    }
}
