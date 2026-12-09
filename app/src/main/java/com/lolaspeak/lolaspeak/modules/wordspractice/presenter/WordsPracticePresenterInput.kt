package com.lolaspeak.lolaspeak.modules.wordspractice.presenter

import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface WordsPracticePresenterInput {
    fun presentCounter()
    fun presentPermissionRequest()
    fun close()
    fun presentWordsPracticeItems(items: List<WordsPracticeItem>)
    fun presentEmptyPracticeItems()
    fun stopAudio()
    fun showLoader()
    fun hideLoader()
    fun presentPracticeItem(index: Int)
    fun presentPracticeItemCheck(index: Int)
    fun releaseResources()
    fun presentWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String)
    fun presentGrammarIssueReportModal(contentId: Int)
    fun presentNextButtonState(visible: Boolean)
    fun presentBottomGradient(visible: Boolean, correct: Boolean)
    fun playCongratulationAudio()
    fun stopCongratulationAudio()
    fun presentTextToSpeech(word: String)
    fun presentVoiceOver(audio: String)
    fun presentWordAudioDone()
    fun presentSpacedRepetitionModal(visible: Boolean)
    fun presentRewardScreen(
        words: List<Int>,
        correctAmount: Int,
        exercisesAmount: Int,
        wordsLearnedBeforePractice: Int,
        wordsInProgressBeforePractice: Int,
    )
    fun presentGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean)
    fun presentActivityPackIdAndWordsResult(packId: Int, words: List<Int>)
    fun presentRecognitionResult(
        index: Int,
        textSource: String,
        hypothesis: String,
        indices: List<WordIndex>,
    )
    fun presentRecognitionProcessing(index: Int)
    fun presentRecordingFinished(index: Int, filepath: String)
    fun presentFinalRecognitionResult(index: Int)
    fun presentRecognitionError(index: Int)
    fun presentUserIsSpeaking(index: Int, speaking: Boolean)
    fun presentUserSpeechAmplitude(index: Int, amplitude: Int)
    fun presentExtraRecognitionText(index: Int, recognizedText: String)
    fun presentCantSpeakHint()
    fun presentLanguagesScreen()
    fun presentActivityNextPracticeResult(nextPractice: GrammarNextPractice)
    fun presentTheoryButtonState(visible: Boolean)
    fun presentTheory(theoryId: Int)
}
