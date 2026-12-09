package com.lolaspeak.lolaspeak.modules.studybuddy.presenter

import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class StudyBuddyPresenter(
    private val activity: WeakReference<StudyBuddyActivityInput>
) : StudyBuddyPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentPermissionRequest() {
        activity.get()?.displayPermissionRequest()
    }

    override fun presentPermissionCheckSuccess() {
        activity.get()?.displayPermissionCheckSuccess()
    }

    override fun presentMediaVolumeMutedAlert() {
        activity.get()?.displayMediaVolumeMutedAlert()
    }

    override fun presentMessageStep(step: StudyBuddyMessageStep) {
        activity.get()?.displayMessageStep(step)
    }

    override fun presentWordStep(step: StudyBuddyWordStep, isRepeatAfterMistake: Boolean) {
        activity.get()?.displayWordStep(step, isRepeatAfterMistake)
    }

    override fun presentPhraseStep(step: StudyBuddyPhraseStep, isRepeatAfterMistake: Boolean) {
        activity.get()?.displayPhraseStep(step, isRepeatAfterMistake)
    }

    override fun presentInitialUIState(stepsCount: Int) {
        activity.get()?.displayInitialUIState(stepsCount)
    }

    override fun presentUserSpeechAmplitude(amplitude: Int) {
        activity.get()?.displayUserSpeechAmplitude(amplitude)
    }

    override fun presentStartRecording() {
        activity.get()?.displayStartRecording()
    }

    override fun presentUserIsSpeaking(isSpeaking: Boolean) {
        activity.get()?.displayUserIsSpeaking(isSpeaking)
    }

    override fun presentRecordingAnimation() {
        activity.get()?.displayRecordingAnimation()
    }

    override fun presentHint(hintText: String, favoritesAvailable: Boolean) {
        activity.get()?.displayHint(hintText, favoritesAvailable)
    }

    override fun presentHintAudio(hintAudio: String) {
        activity.get()?.displayHintAudio(hintAudio)
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun presentFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        activity.get()?.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }

    override fun presentMistakeDetails(
        originalText: String,
        originalTextEnglish: String,
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        incorrectMeaning: Boolean
    ) {
        activity.get()?.displayMistakeDetails(
            originalText,
            originalTextEnglish,
            recognizedText,
            correctedText,
            mistakeIndices,
            improvedIndices,
            incorrectMeaning
        )
    }

    override fun presentIssueReportModal(wordId: Int?, phraseId: Int?) {
        activity.get()?.displayIssueReportModal(wordId, phraseId)
    }

    override fun presentWordAddedNotification(word: String) {
        activity.get()?.displayWordAddedNotification(word)
    }

    override fun presentRecordingFinished() {
        activity.get()?.displayRecordingFinished()
    }

    override fun presentAnswerIsCorrect(recognizedText: String) {
        activity.get()?.displayAnswerIsCorrect(recognizedText)
    }

    override fun presentAnswerIsIncorrect(recognizedText: String, showMistakeButton: Boolean) {
        activity.get()?.displayAnswerIsIncorrect(recognizedText, showMistakeButton)
    }

    override fun presentCorrectedWordAnswer(step: StudyBuddyWordStep) {
        activity.get()?.displayCorrectedWordAnswer(step)
    }

    override fun presentCorrectedPhraseAnswer(step: StudyBuddyPhraseStep) {
        activity.get()?.displayCorrectedPhraseAnswer(step)
    }

    override fun presentTaskAudioStop() {
        activity.get()?.displayTaskAudioStop()
    }

    override fun presentRewardScreen(resultItems: List<StudyBuddyResultItem>) {
        activity.get()?.displayRewardScreen(resultItems)
    }

    override fun presentMessageStepPause() {
        activity.get()?.displayMessageStepPause()
    }

    override fun presentWordStepPause(step: StudyBuddyWordStep) {
        activity.get()?.displayWordStepPause(step)
    }

    override fun presentPhraseStepPause(step: StudyBuddyPhraseStep) {
        activity.get()?.displayPhraseStepPause(step)
    }
}
