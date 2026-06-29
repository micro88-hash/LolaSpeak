package com.lolaspeak.lolaspeak.modules.chatpractice.presenter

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
interface ChatPracticePresenterInput {

    fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask): Unit
    fun close(): Unit
    fun hideUserAnswerInProgressOverlay(): Unit
    fun presentBottomPanelsHidden(withAnimation: Boolean): Unit
    fun presentCleanText(): Unit
    fun presentCleanTranscription(targetSymbols: List<String>): Unit
    fun presentCongratulation(): Unit
    fun presentContinueChat(): Unit
    fun presentCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit
    fun presentEmptyFreeSpeakingResult(): Unit
    fun presentEmptyGuidedSpeakingResult(translationsEnabled: Boolean): Unit
    fun presentEmptyIntonationPlayers(): Unit
    fun presentFavoritesScreen(phraseId: Int, phraseText: String, translation: String, chatDifficulty: String, topicId: Int, speakerName: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun presentFinishView(): Unit
    fun presentFreeSpeakingHeader(totalTasks: Int, completedTasks: Int): Unit
    fun presentFreeSpeakingHint(visible: Boolean, hintText: String): Unit
    fun presentFreeSpeakingHintSkeleton(visible: Boolean): Unit
    fun presentFreeSpeakingResult(recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>, nativeness: Nativeness, goalCompleted: Boolean): Unit
    fun presentFreeSpeakingRewardScreen(score: Int, totalTasks: Int, completedTasks: Int, wordsSpoken: Int, nativeness: Int, level: String, available: Boolean): Unit
    fun presentFreeSpeakingTooltips(): Unit
    fun presentFreeSpeakingTranslationReady(itemIndex: Int): Unit
    fun presentFreeSpeakingVoice(voiceName: String): Unit
    fun presentGrammarSuggestions(recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>): Unit
    fun presentGuidedSpeakingResult(targetText: String, correctMeaning: Boolean, recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>): Unit
    fun presentGuidedSpeakingRewardScreen(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit
    fun presentIntonationResult(audioSource: String, imageSource: String): Unit
    fun presentIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit
    fun presentItemsShowAudioOnlyState(): Unit
    fun presentLanguagesScreen(): Unit
    fun presentLinkingResult(result: Boolean): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLocalTextToSpeech(text: String): Unit
    fun presentMessages(messages: List<ChatMessageItem>): Unit
    fun presentMessagesEnabledState(enabled: Boolean): Unit
    fun presentNativeAudioAnimationPlay(slowMode: Boolean): Unit
    fun presentNativeAudioAnimationStop(): Unit
    fun presentNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int): Unit
    fun presentPartnerIsTyping(withName: Boolean): Unit
    fun presentPhraseButtonsState(enabled: Boolean): Unit
    fun presentProgressUpdate(value: Int): Unit
    fun presentReadingChatRewardScreen(quality: Int, chatId: Int, challengeId: Integer, showGuidedSpeakingButton: Boolean): Unit
    fun presentRecognitionError(): Unit
    fun presentRecognitionModel(visible: Boolean, type: String): Unit
    fun presentRecognitionPhrase(textSource: String, indices: List<WordIndex>): Unit
    fun presentRecordingFinished(): Unit
    fun presentRecordingProgressStart(duration: Long): Unit
    fun presentRecordingProgressStop(): Unit
    fun presentRemoteTextToSpeech(ttsFile: File): Unit
    fun presentReplayUserAudioButtonState(isPlaying: Boolean): Unit
    fun presentShowAudioOnlyButton(showAudioOnly: Boolean): Unit
    fun presentStartOverView(): Unit
    fun presentStopIntonationAudio(): Unit
    fun presentStopPlayingAllRecordings(): Unit
    fun presentStopPlayingAllRecordingsExcluding(excludingIndex: Int): Unit
    fun presentTasksUpdate(totalTasks: Int, completedTasks: Int, newCompletedTasks: List<FreeSpeakingTask>): Unit
    fun presentTextLengthLimitWarning(): Unit
    fun presentTextToSpeechInitialization(): Unit
    fun presentTextToSpeechStop(): Unit
    fun presentTranscriptionResult(result: ProcessedPronunciationResult): Unit
    fun presentTryAgainTooltip(visible: Boolean): Unit
    fun presentTryAgainView(): Unit
    fun presentTtsCompleted(): Unit
    fun presentUserAudioPreview(filepath: String, showAudioButton: Boolean): Unit
    fun presentUserInputControlsView(): Unit
    fun presentUserIntonationPlayer(visible: Boolean): Unit
    fun presentUserIsSpeaking(isSpeaking: Boolean): Unit
    fun presentUserSpeechAmplitude(amplitude: Int): Unit
    fun presentWatchVideo(watchVideoId: Int, showFavorites: Boolean): Unit
    fun presentWordsCollectionSelector(): Unit
    fun showUserAnswerInProgressOverlay(): Unit
    fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean): Unit
}
