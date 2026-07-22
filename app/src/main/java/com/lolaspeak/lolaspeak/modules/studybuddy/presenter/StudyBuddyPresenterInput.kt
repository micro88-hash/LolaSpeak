package com.lolaspeak.lolaspeak.modules.studybuddy.presenter

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface StudyBuddyPresenterInput {

    fun close(): Unit
    fun presentAnswerIsCorrect(recognizedText: String): Unit
    fun presentAnswerIsIncorrect(recognizedText: String, showMistakeButton: Boolean): Unit
    fun presentCorrectedPhraseAnswer(step: StudyBuddyPhraseStep): Unit
    fun presentCorrectedWordAnswer(step: StudyBuddyWordStep): Unit
    fun presentFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ): Unit
    fun presentHint(hintText: String, favoritesAvailable: Boolean): Unit
    fun presentHintAudio(hintAudio: String): Unit
    fun presentInitialUIState(stepsCount: Int): Unit
    fun presentIssueReportModal(wordId: Int?, phraseId: Int?): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentMediaVolumeMutedAlert(): Unit
    fun presentMessageStep(step: StudyBuddyMessageStep): Unit
    fun presentMessageStepPause(): Unit
    fun presentMistakeDetails(
        originalText: String,
        originalTextEnglish: String,
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        incorrectMeaning: Boolean
    ): Unit
    fun presentPermissionCheckSuccess(): Unit
    fun presentPermissionRequest(): Unit
    fun presentPhraseStep(step: StudyBuddyPhraseStep, isRepeatAfterMistake: Boolean): Unit
    fun presentPhraseStepPause(step: StudyBuddyPhraseStep): Unit
    fun presentRecordingAnimation(): Unit
    fun presentRecordingFinished(): Unit
    fun presentRewardScreen(resultItems: List<StudyBuddyResultItem>): Unit
    fun presentStartRecording(): Unit
    fun presentTaskAudioStop(): Unit
    fun presentUserIsSpeaking(isSpeaking: Boolean): Unit
    fun presentUserSpeechAmplitude(amplitude: Int): Unit
    fun presentWordAddedNotification(word: String): Unit
    fun presentWordStep(step: StudyBuddyWordStep, isRepeatAfterMistake: Boolean): Unit
    fun presentWordStepPause(step: StudyBuddyWordStep): Unit
    fun presentWordsCollectionSelector(): Unit
}
