package com.lolaspeak.lolaspeak.modules.chatpractice.activity

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult.Nativeness
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.io.File

interface ChatPracticeActivityInput {

    fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask?)
    fun close()
    fun displayBottomPanelsHidden(withAnimation: Boolean)
    fun displayCleanText()
    fun displayCleanTranscription(targetSymbols: List<String>)
    fun displayCongratulation()
    fun displayContinueChat()
    fun displayCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed)
    fun displayEmptyFreeSpeakingResult()
    fun displayEmptyGuidedSpeakingResult(translationsEnabled: Boolean)
    fun displayEmptyIntonationPlayers()
    fun displayFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        translation: String,
        chatDifficulty: String,
        topicId: Int,
        speakerName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
    fun displayFinishView()
    fun displayFreeSpeakingHeader(totalTasks: Int, completedTasks: Int)
    fun displayFreeSpeakingHint(visible: Boolean, hintText: String)
    fun displayFreeSpeakingHintSkeleton(visible: Boolean)
    fun displayFreeSpeakingResult(
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>,
        nativeness: Nativeness?,
        goalCompleted: Boolean
    )
    fun displayFreeSpeakingRewardScreen(
        score: Int,
        totalTasks: Int,
        completedTasks: Int,
        wordsSpoken: Int,
        nativeness: Int,
        level: String,
        available: Boolean
    )
    fun displayFreeSpeakingTooltips()
    fun displayFreeSpeakingTranslationReady(itemIndex: Int)
    fun displayFreeSpeakingVoice(voiceName: String)
    fun displayGrammarSuggestions(
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>
    )
    fun displayGuidedSpeakingResult(
        targetText: String,
        correctMeaning: Boolean,
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>
    )
    fun displayGuidedSpeakingRewardScreen(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int)
    fun displayIntonationResult(audioSource: String, imageSource: String)
    fun displayIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean)
    fun displayItemsShowAudioOnlyState()
    fun displayLanguagesScreen()
    fun displayLinkingResult(result: Boolean)
    fun displayLoaderState(visible: Boolean)
    fun displayLocalTextToSpeech(text: String)
    fun displayMessages(messages: List<ChatMessageItem>)
    fun displayMessagesEnabledState(enabled: Boolean)
    fun displayNativeAudioAnimationPlay(slowMode: Boolean)
    fun displayNativeAudioAnimationStop()
    fun displayNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int)
    fun displayPartnerIsTyping(withName: Boolean)
    fun displayPhraseButtonsState(enabled: Boolean)
    fun displayProgressUpdate(value: Int)
    fun displayReadingChatRewardScreen(quality: Int, chatId: Int, challengeId: Int?, showGuidedSpeakingButton: Boolean)
    fun displayRecognitionError()
    fun displayRecognitionModel(visible: Boolean, type: String)
    fun displayRecognitionPhrase(textSource: String, indices: List<WordIndex>)
    fun displayRecordingFinished()
    fun displayRecordingProgressStart(duration: Long)
    fun displayRecordingProgressStop()
    fun displayRemoteTextToSpeech(ttsFile: File)
    fun displayReplayUserAudioButtonState(isPlaying: Boolean)
    fun displayShowAudioOnlyButton(showAudioOnly: Boolean)
    fun displayStartOverView()
    fun displayStopIntonationAudio()
    fun displayStopPlayingAllRecordings()
    fun displayStopPlayingAllRecordingsExcluding(excludingIndex: Int)
    fun displayTasksUpdate(totalTasks: Int, completedTasks: Int, newCompletedTasks: List<FreeSpeakingTask>)
    fun displayTextLengthLimitWarning()
    fun displayTextToSpeechInitialization()
    fun displayTextToSpeechStop()
    fun displayTranscriptionResult(result: ProcessedPronunciationResult)
    fun displayTryAgainTooltip(visible: Boolean)
    fun displayTryAgainView()
    fun displayTtsCompleted()
    fun displayUserAudioPreview(filepath: String, showAudioButton: Boolean)
    fun displayUserInputControlsView()
    fun displayUserIntonationPlayer(visible: Boolean)
    fun displayUserIsSpeaking(isSpeaking: Boolean)
    fun displayUserSpeechAmplitude(amplitude: Int)
    fun displayWatchVideo(watchVideoId: Int, showFavorites: Boolean)
    fun displayWordsCollectionSelector()
    fun hideUserAnswerInProgressOverlay()
    fun showUserAnswerInProgressOverlay()
    fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean)
}
