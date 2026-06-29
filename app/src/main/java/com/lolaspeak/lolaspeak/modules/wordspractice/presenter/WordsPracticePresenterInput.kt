package com.lolaspeak.lolaspeak.modules.wordspractice.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
interface WordsPracticePresenterInput {

    fun close(): Unit
    fun hideLoader(): Unit
    fun playCongratulationAudio(): Unit
    fun presentActivityNextPracticeResult(nextPractice: GrammarNextPractice): Unit
    fun presentActivityPackIdAndWordsResult(packId: Int, words: List<Integer>): Unit
    fun presentBottomGradient(visible: Boolean, correct: Boolean): Unit
    fun presentCantSpeakHint(): Unit
    fun presentCounter(): Unit
    fun presentEmptyPracticeItems(): Unit
    fun presentExtraRecognitionText(index: Int, recognizedText: String): Unit
    fun presentFinalRecognitionResult(index: Int): Unit
    fun presentGrammarIssueReportModal(contentId: Int): Unit
    fun presentGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit
    fun presentLanguagesScreen(): Unit
    fun presentNextButtonState(visible: Boolean): Unit
    fun presentPermissionRequest(): Unit
    fun presentPracticeItem(index: Int): Unit
    fun presentPracticeItemCheck(index: Int): Unit
    fun presentRecognitionError(index: Int): Unit
    fun presentRecognitionProcessing(index: Int): Unit
    fun presentRecognitionResult(index: Int, textSource: String, hypothesis: String, indices: List<WordIndex>): Unit
    fun presentRecordingFinished(index: Int, filepath: String): Unit
    fun presentRewardScreen(words: List<Integer>, correctAmount: Int, exercisesAmount: Int, wordsLearnedBeforePractice: Int, wordsInProgressBeforePractice: Int): Unit
    fun presentSpacedRepetitionModal(visible: Boolean): Unit
    fun presentTextToSpeech(word: String): Unit
    fun presentTheory(theoryId: Int): Unit
    fun presentTheoryButtonState(visible: Boolean): Unit
    fun presentUserIsSpeaking(index: Int, speaking: Boolean): Unit
    fun presentUserSpeechAmplitude(index: Int, amplitude: Int): Unit
    fun presentVoiceOver(audio: String): Unit
    fun presentWordAudioDone(): Unit
    fun presentWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String): Unit
    fun presentWordsPracticeItems(items: List<WordsPracticeItem>): Unit
    fun releaseResources(): Unit
    fun showLoader(): Unit
    fun stopAudio(): Unit
    fun stopCongratulationAudio(): Unit
}
