package com.lolaspeak.lolaspeak.modules.wordspractice.activity

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
interface WordsPracticeActivityInput {

    fun close(): Unit
    fun displayActivityNextPracticeResult(nextPractice: GrammarNextPractice): Unit
    fun displayActivityPackIdAndWordsResult(packId: Int, words: List<Integer>): Unit
    fun displayBottomGradient(visible: Boolean, correct: Boolean): Unit
    fun displayCantSpeakHint(): Unit
    fun displayCounter(): Unit
    fun displayEmptyPracticeItems(): Unit
    fun displayExtraRecognitionText(index: Int, recognizedText: String): Unit
    fun displayFinalRecognitionResult(index: Int): Unit
    fun displayGrammarIssueReportModal(contentId: Int): Unit
    fun displayGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit
    fun displayLanguagesScreen(): Unit
    fun displayNextButtonState(visible: Boolean): Unit
    fun displayPermissionRequest(): Unit
    fun displayPracticeItem(index: Int): Unit
    fun displayPracticeItemCheck(index: Int): Unit
    fun displayRecognitionError(index: Int): Unit
    fun displayRecognitionProcessing(index: Int): Unit
    fun displayRecognitionResult(index: Int, textSource: String, hypothesis: String, indices: List<WordIndex>): Unit
    fun displayRecordingFinished(index: Int, filepath: String): Unit
    fun displayRewardScreen(words: List<Integer>, correctAmount: Int, exercisesAmount: Int, wordsLearnedBeforePractice: Int, wordsInProgressBeforePractice: Int): Unit
    fun displaySpacedRepetitionModal(visible: Boolean): Unit
    fun displayTextToSpeech(word: String): Unit
    fun displayTheory(theoryId: Int): Unit
    fun displayTheoryButtonState(visible: Boolean): Unit
    fun displayUserIsSpeaking(index: Int, speaking: Boolean): Unit
    fun displayUserSpeechAmplitude(index: Int, amplitude: Int): Unit
    fun displayVoiceOver(audio: String): Unit
    fun displayWordAudioDone(): Unit
    fun displayWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String): Unit
    fun displayWordsPracticeItems(items: List<WordsPracticeItem>): Unit
    fun hideLoader(): Unit
    fun playCongratulationAudio(): Unit
    fun releaseResources(): Unit
    fun showLoader(): Unit
    fun stopAudio(): Unit
    fun stopCongratulationAudio(): Unit
}
