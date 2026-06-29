package com.lolaspeak.lolaspeak.modules.chatpractice.activity

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.io.File
import java.util.List
interface ChatPracticeActivityInput {

    fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask): Unit
    fun close(): Unit
    fun displayBottomPanelsHidden(withAnimation: Boolean): Unit
    fun displayCleanText(): Unit
    fun displayCleanTranscription(targetSymbols: List<String>): Unit
    fun displayCongratulation(): Unit
    fun displayContinueChat(): Unit
    fun displayCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit
    fun displayEmptyFreeSpeakingResult(): Unit
    fun displayEmptyGuidedSpeakingResult(translationsEnabled: Boolean): Unit
    fun displayEmptyIntonationPlayers(): Unit
    fun displayFavoritesScreen(phraseId: Int, phraseText: String, translation: String, chatDifficulty: String, topicId: Int, speakerName: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun displayFinishView(): Unit
    fun displayFreeSpeakingHeader(totalTasks: Int, completedTasks: Int): Unit
    fun displayFreeSpeakingHint(visible: Boolean, hintText: String): Unit
    fun displayFreeSpeakingHintSkeleton(visible: Boolean): Unit
    fun displayFreeSpeakingResult(recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>, nativeness: Nativeness, goalCompleted: Boolean): Unit
    fun displayFreeSpeakingRewardScreen(score: Int, totalTasks: Int, completedTasks: Int, wordsSpoken: Int, nativeness: Int, level: String, available: Boolean): Unit
    fun displayFreeSpeakingTooltips(): Unit
    fun displayFreeSpeakingTranslationReady(itemIndex: Int): Unit
    fun displayFreeSpeakingVoice(voiceName: String): Unit
    fun displayGrammarSuggestions(recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>): Unit
    fun displayGuidedSpeakingResult(targetText: String, correctMeaning: Boolean, recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>): Unit
    fun displayGuidedSpeakingRewardScreen(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit
    fun displayIntonationResult(audioSource: String, imageSource: String): Unit
    fun displayIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit
    fun displayItemsShowAudioOnlyState(): Unit
    fun displayLanguagesScreen(): Unit
    fun displayLinkingResult(result: Boolean): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayLocalTextToSpeech(text: String): Unit
    fun displayMessages(messages: List<ChatMessageItem>): Unit
    fun displayMessagesEnabledState(enabled: Boolean): Unit
    fun displayNativeAudioAnimationPlay(slowMode: Boolean): Unit
    fun displayNativeAudioAnimationStop(): Unit
    fun displayNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int): Unit
    fun displayPartnerIsTyping(withName: Boolean): Unit
    fun displayPhraseButtonsState(enabled: Boolean): Unit
    fun displayProgressUpdate(value: Int): Unit
    fun displayReadingChatRewardScreen(quality: Int, chatId: Int, challengeId: Integer, showGuidedSpeakingButton: Boolean): Unit
    fun displayRecognitionError(): Unit
    fun displayRecognitionModel(visible: Boolean, type: String): Unit
    fun displayRecognitionPhrase(textSource: String, indices: List<WordIndex>): Unit
    fun displayRecordingFinished(): Unit
    fun displayRecordingProgressStart(duration: Long): Unit
    fun displayRecordingProgressStop(): Unit
    fun displayRemoteTextToSpeech(ttsFile: File): Unit
    fun displayReplayUserAudioButtonState(isPlaying: Boolean): Unit
    fun displayShowAudioOnlyButton(showAudioOnly: Boolean): Unit
    fun displayStartOverView(): Unit
    fun displayStopIntonationAudio(): Unit
    fun displayStopPlayingAllRecordings(): Unit
    fun displayStopPlayingAllRecordingsExcluding(excludingIndex: Int): Unit
    fun displayTasksUpdate(totalTasks: Int, completedTasks: Int, newCompletedTasks: List<FreeSpeakingTask>): Unit
    fun displayTextLengthLimitWarning(): Unit
    fun displayTextToSpeechInitialization(): Unit
    fun displayTextToSpeechStop(): Unit
    fun displayTranscriptionResult(result: ProcessedPronunciationResult): Unit
    fun displayTryAgainTooltip(visible: Boolean): Unit
    fun displayTryAgainView(): Unit
    fun displayTtsCompleted(): Unit
    fun displayUserAudioPreview(filepath: String, showAudioButton: Boolean): Unit
    fun displayUserInputControlsView(): Unit
    fun displayUserIntonationPlayer(visible: Boolean): Unit
    fun displayUserIsSpeaking(isSpeaking: Boolean): Unit
    fun displayUserSpeechAmplitude(amplitude: Int): Unit
    fun displayWatchVideo(watchVideoId: Int, showFavorites: Boolean): Unit
    fun displayWordsCollectionSelector(): Unit
    fun hideUserAnswerInProgressOverlay(): Unit
    fun showUserAnswerInProgressOverlay(): Unit
    fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean): Unit
}
