package com.lolaspeak.lolaspeak.modules.chatpractice.presenter

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult.Nativeness
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.io.File

interface ChatPracticePresenterInput {

    fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask?)

    fun close()

    fun hideUserAnswerInProgressOverlay()

    fun presentBottomPanelsHidden(withAnimation: Boolean)

    fun presentCleanText()

    fun presentCleanTranscription(targetSymbols: List<String>)

    fun presentCongratulation()

    fun presentContinueChat()

    fun presentCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed)

    fun presentEmptyFreeSpeakingResult()

    fun presentEmptyGuidedSpeakingResult(translationsEnabled: Boolean)

    fun presentEmptyIntonationPlayers()

    fun presentFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        translation: String,
        chatDifficulty: String,
        topicId: Int,
        speakerName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )

    fun presentFinishView()

    fun presentFreeSpeakingHeader(totalTasks: Int, completedTasks: Int)

    fun presentFreeSpeakingHint(visible: Boolean, hintText: String)

    fun presentFreeSpeakingHintSkeleton(visible: Boolean)

    fun presentFreeSpeakingResult(
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>,
        nativeness: Nativeness,
        goalCompleted: Boolean
    )

    fun presentFreeSpeakingRewardScreen(
        score: Int,
        totalTasks: Int,
        completedTasks: Int,
        wordsSpoken: Int,
        nativeness: Int,
        level: String,
        available: Boolean
    )

    fun presentFreeSpeakingTooltips()

    fun presentFreeSpeakingTranslationReady(itemIndex: Int)

    fun presentFreeSpeakingVoice(voiceName: String)

    fun presentGrammarSuggestions(
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>
    )

    fun presentGuidedSpeakingResult(
        targetText: String,
        correctMeaning: Boolean,
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>
    )

    fun presentGuidedSpeakingRewardScreen(
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    )

    fun presentIntonationResult(audioSource: String, imageSource: String)

    fun presentIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean)

    fun presentItemsShowAudioOnlyState()

    fun presentLanguagesScreen()

    fun presentLinkingResult(result: Boolean)

    fun presentLoaderState(visible: Boolean)

    fun presentLocalTextToSpeech(text: String)

    fun presentMessages(messages: List<ChatMessageItem>)

    fun presentMessagesEnabledState(enabled: Boolean)

    fun presentNativeAudioAnimationPlay(slowMode: Boolean)

    fun presentNativeAudioAnimationStop()

    fun presentNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int)

    fun presentPartnerIsTyping(withName: Boolean)

    fun presentPhraseButtonsState(enabled: Boolean)

    fun presentProgressUpdate(value: Int)

    fun presentReadingChatRewardScreen(
        quality: Int,
        chatId: Int,
        challengeId: Int?,
        showGuidedSpeakingButton: Boolean
    )

    fun presentRecognitionError()

    fun presentRecognitionModel(visible: Boolean, type: String)

    fun presentRecognitionPhrase(textSource: String, indices: List<WordIndex>)

    fun presentRecordingFinished()

    fun presentRecordingProgressStart(duration: Long)

    fun presentRecordingProgressStop()

    fun presentRemoteTextToSpeech(ttsFile: File)

    fun presentReplayUserAudioButtonState(isPlaying: Boolean)

    fun presentShowAudioOnlyButton(showAudioOnly: Boolean)

    fun presentStartOverView()

    fun presentStopIntonationAudio()

    fun presentStopPlayingAllRecordings()

    fun presentStopPlayingAllRecordingsExcluding(excludingIndex: Int)

    fun presentTasksUpdate(totalTasks: Int, completedTasks: Int, newCompletedTasks: List<FreeSpeakingTask>)

    fun presentTextLengthLimitWarning()

    fun presentTextToSpeechInitialization()

    fun presentTextToSpeechStop()

    fun presentTranscriptionResult(result: ProcessedPronunciationResult)

    fun presentTryAgainTooltip(visible: Boolean)

    fun presentTryAgainView()

    fun presentTtsCompleted()

    fun presentUserAudioPreview(filepath: String, showAudioButton: Boolean)

    fun presentUserInputControlsView()

    fun presentUserIntonationPlayer(visible: Boolean)

    fun presentUserIsSpeaking(isSpeaking: Boolean)

    fun presentUserSpeechAmplitude(amplitude: Int)

    fun presentWatchVideo(watchVideoId: Int, showFavorites: Boolean)

    fun presentWordsCollectionSelector()

    fun showUserAnswerInProgressOverlay()

    fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean)
}
