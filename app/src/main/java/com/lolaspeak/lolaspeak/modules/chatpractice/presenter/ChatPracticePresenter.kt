package com.lolaspeak.lolaspeak.modules.chatpractice.presenter

import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.io.File
import java.lang.ref.WeakReference
import java.util.List
class ChatPracticePresenter : ChatPracticePresenterInput {
    private var d2: ,
    private var k: ,
    fun ChatPracticePresenter(activity: WeakReference<ChatPracticeActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.close()
    }
    fun presentTextToSpeechInitialization(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTextToSpeechInitialization()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayLoaderState(visible)
    }
    fun presentFreeSpeakingHeader(totalTasks: Int, completedTasks: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingHeader(totalTasks, completedTasks)
    }
    fun presentFreeSpeakingVoice(voiceName: String): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingVoice(voiceName)
    }
    fun presentTasksUpdate(totalTasks: Int, completedTasks: Int, newCompletedTasks: List<FreeSpeakingTask>): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTasksUpdate(totalTasks, completedTasks, newCompletedTasks)
    }
    fun presentNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayNormalHeader(partnerName, title, totalPhrasesCount)
    }
    fun presentProgressUpdate(value: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayProgressUpdate(value)
    }
    fun presentMessages(messages: List<ChatMessageItem>): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayMessages(messages)
    }
    fun presentNativeAudioAnimationPlay(slowMode: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayNativeAudioAnimationPlay(slowMode)
    }
    fun presentNativeAudioAnimationStop(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayNativeAudioAnimationStop()
    }
    fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.bindUserInputControlsView(nextPhrase, currentTask)
    }
    fun presentUserInputControlsView(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayUserInputControlsView()
    }
    fun presentBottomPanelsHidden(withAnimation: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayBottomPanelsHidden(withAnimation)
    }
    fun presentUserIsSpeaking(isSpeaking: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayUserIsSpeaking(isSpeaking)
    }
    fun presentUserSpeechAmplitude(amplitude: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayUserSpeechAmplitude(amplitude)
    }
    fun presentRecordingFinished(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRecordingFinished()
    }
    fun presentRecognitionError(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRecognitionError()
    }
    fun presentRecognitionPhrase(textSource: String, indices: List<WordIndex>): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRecognitionPhrase(textSource, indices)
    }
    fun presentCleanText(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayCleanText()
    }
    fun presentCleanTranscription(targetSymbols: List<String>): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayCleanTranscription(targetSymbols)
    }
    fun showUserAnswerInProgressOverlay(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.showUserAnswerInProgressOverlay()
    }
    fun hideUserAnswerInProgressOverlay(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.hideUserAnswerInProgressOverlay()
    }
    fun presentPartnerIsTyping(withName: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayPartnerIsTyping(withName)
    }
    fun presentFinishView(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFinishView()
    }
    fun presentUserAudioPreview(filepath: String, showAudioButton: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayUserAudioPreview(filepath, showAudioButton)
    }
    fun presentReplayUserAudioButtonState(isPlaying: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayReplayUserAudioButtonState(isPlaying)
    }
    fun presentStartOverView(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayStartOverView()
    }
    fun presentContinueChat(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayContinueChat()
    }
    fun presentTryAgainView(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTryAgainView()
    }
    fun presentReadingChatRewardScreen(quality: Int, chatId: Int, challengeId: Integer, showGuidedSpeakingButton: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayReadingChatRewardScreen(quality, chatId, challengeId, showGuidedSpeakingButton)
    }
    fun presentFreeSpeakingRewardScreen(score: Int, totalTasks: Int, completedTasks: Int, wordsSpoken: Int, nativeness: Int, level: String, available: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingRewardScreen(score, totalTasks, completedTasks, wordsSpoken, nativeness, level, available)
    }
    fun presentGuidedSpeakingRewardScreen(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayGuidedSpeakingRewardScreen(score, phrasesCount, correctMeaning, correctGrammar)
    }
    fun presentCongratulation(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayCongratulation()
    }
    fun presentPhraseButtonsState(enabled: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayPhraseButtonsState(enabled)
    }
    fun presentStopPlayingAllRecordings(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayStopPlayingAllRecordings()
    }
    fun presentStopPlayingAllRecordingsExcluding(excludingIndex: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayStopPlayingAllRecordingsExcluding(excludingIndex)
    }
    fun presentStopIntonationAudio(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayStopIntonationAudio()
    }
    fun presentIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayIssueReportModal(chatId, chatDifficulty, isFreeSpeaking)
    }
    fun presentTranscriptionResult(result: ProcessedPronunciationResult): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTranscriptionResult(result)
    }
    fun presentLinkingResult(result: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayLinkingResult(result)
    }
    fun presentMessagesEnabledState(enabled: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayMessagesEnabledState(enabled)
    }
    fun presentWatchVideo(watchVideoId: Int, showFavorites: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayWatchVideo(watchVideoId, showFavorites)
    }
    fun presentCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayCurrentPlaybackSpeed(speed)
    }
    fun presentFavoritesScreen(phraseId: Int, phraseText: String, translation: String, chatDifficulty: String, topicId: Int, speakerName: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFavoritesScreen(phraseId, phraseText, translation, chatDifficulty, topicId, speakerName, wordsCollectionKind, wordsUserPackId)
    }
    fun presentIntonationResult(audioSource: String, imageSource: String): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayIntonationResult(audioSource, imageSource)
    }
    fun presentUserIntonationPlayer(visible: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayUserIntonationPlayer(visible)
    }
    fun presentEmptyIntonationPlayers(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayEmptyIntonationPlayers()
    }
    fun presentFreeSpeakingResult(recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>, nativeness: Nativeness, goalCompleted: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingResult(recognizedText, correctedText, improvedIndices, mistakeIndices, nativeness, goalCompleted)
    }
    fun presentGuidedSpeakingResult(targetText: String, correctMeaning: Boolean, recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayGuidedSpeakingResult(targetText, correctMeaning, recognizedText, correctedText, improvedIndices, mistakeIndices)
    }
    fun presentGrammarSuggestions(recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayGrammarSuggestions(recognizedText, correctedText, mistakeIndices, improvedIndices)
    }
    fun presentEmptyFreeSpeakingResult(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayEmptyFreeSpeakingResult()
    }
    fun presentEmptyGuidedSpeakingResult(translationsEnabled: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayEmptyGuidedSpeakingResult(translationsEnabled)
    }
    fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.updateGuidedSpeakingHintsAndButtons(translationsEnabled)
    }
    fun presentRecordingProgressStart(duration: Long): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRecordingProgressStart(duration)
    }
    fun presentRecordingProgressStop(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRecordingProgressStop()
    }
    fun presentTextLengthLimitWarning(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTextLengthLimitWarning()
    }
    fun presentFreeSpeakingHint(visible: Boolean, hintText: String): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingHint(visible, hintText)
    }
    fun presentFreeSpeakingHintSkeleton(visible: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingHintSkeleton(visible)
    }
    fun presentFreeSpeakingTranslationReady(itemIndex: Int): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingTranslationReady(itemIndex)
    }
    fun presentShowAudioOnlyButton(showAudioOnly: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayShowAudioOnlyButton(showAudioOnly)
    }
    fun presentItemsShowAudioOnlyState(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayItemsShowAudioOnlyState()
    }
    fun presentFreeSpeakingTooltips(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayFreeSpeakingTooltips()
    }
    fun presentTryAgainTooltip(visible: Boolean): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTryAgainTooltip(visible)
    }
    fun presentTtsCompleted(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTtsCompleted()
    }
    fun presentRemoteTextToSpeech(ttsFile: File): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRemoteTextToSpeech(ttsFile)
    }
    fun presentLocalTextToSpeech(text: String): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayLocalTextToSpeech(text)
    }
    fun presentTextToSpeechStop(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayTextToSpeechStop()
    }
    fun presentWordsCollectionSelector(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayWordsCollectionSelector()
    }
    fun presentLanguagesScreen(): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayLanguagesScreen()
    }
    fun presentRecognitionModel(visible: Boolean, type: String): Unit {
        val chatPracticeActivityInput: ChatPracticeActivityInput = activity.get()
        if (chatPracticeActivityInput != null) {
        chatPracticeActivityInput.displayRecognitionModel(visible, type)
    }
}
