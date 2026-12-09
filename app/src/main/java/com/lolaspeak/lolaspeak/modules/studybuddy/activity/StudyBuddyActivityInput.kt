package com.lolaspeak.lolaspeak.modules.studybuddy.activity

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface StudyBuddyActivityInput {

    fun close(): Unit
    fun displayAnswerIsCorrect(recognizedText: String): Unit
    fun displayAnswerIsIncorrect(recognizedText: String, showMistakeButton: Boolean): Unit
    fun displayCorrectedPhraseAnswer(step: StudyBuddyPhraseStep): Unit
    fun displayCorrectedWordAnswer(step: StudyBuddyWordStep): Unit
    fun displayFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ): Unit
    fun displayHint(hintText: String, favoritesAvailable: Boolean): Unit
    fun displayHintAudio(hintAudio: String): Unit
    fun displayInitialUIState(stepsCount: Int): Unit
    fun displayIssueReportModal(wordId: Int?, phraseId: Int?): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayMediaVolumeMutedAlert(): Unit
    fun displayMessageStep(step: StudyBuddyMessageStep): Unit
    fun displayMessageStepPause(): Unit
    fun displayMistakeDetails(
        originalText: String,
        originalTextEnglish: String,
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        incorrectMeaning: Boolean
    ): Unit
    fun displayPermissionCheckSuccess(): Unit
    fun displayPermissionRequest(): Unit
    fun displayPhraseStep(step: StudyBuddyPhraseStep, isRepeatAfterMistake: Boolean): Unit
    fun displayPhraseStepPause(step: StudyBuddyPhraseStep): Unit
    fun displayRecordingAnimation(): Unit
    fun displayRecordingFinished(): Unit
    fun displayRewardScreen(resultItems: List<StudyBuddyResultItem>): Unit
    fun displayStartRecording(): Unit
    fun displayTaskAudioStop(): Unit
    fun displayUserIsSpeaking(speaking: Boolean): Unit
    fun displayUserSpeechAmplitude(amplitude: Int): Unit
    fun displayWordAddedNotification(word: String): Unit
    fun displayWordStep(step: StudyBuddyWordStep, isRepeatAfterMistake: Boolean): Unit
    fun displayWordStepPause(step: StudyBuddyWordStep): Unit
    fun displayWordsCollectionSelector(): Unit
}
