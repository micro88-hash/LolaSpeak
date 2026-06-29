package com.lolaspeak.lolaspeak.modules.studybuddy.presenter

import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference
import java.util.List
class StudyBuddyPresenter : StudyBuddyPresenterInput {
    private var k: ,
    fun StudyBuddyPresenter(activity: WeakReference<StudyBuddyActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayLoaderState(visible)
    }
    fun presentPermissionRequest(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayPermissionRequest()
    }
    fun presentPermissionCheckSuccess(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayPermissionCheckSuccess()
    }
    fun presentMediaVolumeMutedAlert(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayMediaVolumeMutedAlert()
    }
    fun presentMessageStep(step: StudyBuddyMessageStep): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayMessageStep(step)
    }
    fun presentWordStep(step: StudyBuddyWordStep, isRepeatAfterMistake: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayWordStep(step, isRepeatAfterMistake)
    }
    fun presentPhraseStep(step: StudyBuddyPhraseStep, isRepeatAfterMistake: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayPhraseStep(step, isRepeatAfterMistake)
    }
    fun presentInitialUIState(stepsCount: Int): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayInitialUIState(stepsCount)
    }
    fun presentUserSpeechAmplitude(amplitude: Int): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayUserSpeechAmplitude(amplitude)
    }
    fun presentStartRecording(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayStartRecording()
    }
    fun presentUserIsSpeaking(isSpeaking: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayUserIsSpeaking(isSpeaking)
    }
    fun presentRecordingAnimation(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayRecordingAnimation()
    }
    fun presentHint(hintText: String, favoritesAvailable: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayHint(hintText, favoritesAvailable)
    }
    fun presentHintAudio(hintAudio: String): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayHintAudio(hintAudio)
    }
    fun presentWordsCollectionSelector(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayWordsCollectionSelector()
    }
    fun presentFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
    fun presentMistakeDetails(originalText: String, originalTextEnglish: String, recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, incorrectMeaning: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayMistakeDetails(originalText, originalTextEnglish, recognizedText, correctedText, mistakeIndices, improvedIndices, incorrectMeaning)
    }
    fun presentIssueReportModal(wordId: Integer, phraseId: Integer): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayIssueReportModal(wordId, phraseId)
    }
    fun presentWordAddedNotification(word: String): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayWordAddedNotification(word)
    }
    fun presentRecordingFinished(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayRecordingFinished()
    }
    fun presentAnswerIsCorrect(recognizedText: String): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayAnswerIsCorrect(recognizedText)
    }
    fun presentAnswerIsIncorrect(recognizedText: String, showMistakeButton: Boolean): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayAnswerIsIncorrect(recognizedText, showMistakeButton)
    }
    fun presentCorrectedWordAnswer(step: StudyBuddyWordStep): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayCorrectedWordAnswer(step)
    }
    fun presentCorrectedPhraseAnswer(step: StudyBuddyPhraseStep): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayCorrectedPhraseAnswer(step)
    }
    fun presentTaskAudioStop(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayTaskAudioStop()
    }
    fun presentRewardScreen(resultItems: List<StudyBuddyResultItem>): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayRewardScreen(resultItems)
    }
    fun presentMessageStepPause(): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayMessageStepPause()
    }
    fun presentWordStepPause(step: StudyBuddyWordStep): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayWordStepPause(step)
    }
    fun presentPhraseStepPause(step: StudyBuddyPhraseStep): Unit {
        val studyBuddyActivityInput: StudyBuddyActivityInput = activity.get()
        if (studyBuddyActivityInput != null) {
        studyBuddyActivityInput.displayPhraseStepPause(step)
    }
}
