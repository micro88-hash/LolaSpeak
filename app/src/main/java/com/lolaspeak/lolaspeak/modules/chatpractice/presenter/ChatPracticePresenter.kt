package com.lolaspeak.lolaspeak.modules.chatpractice.presenter

import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult.Nativeness
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.io.File
import java.lang.ref.WeakReference

class ChatPracticePresenter(
    private val activity: WeakReference<ChatPracticeActivityInput>,
) : ChatPracticePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTextToSpeechInitialization() {
        activity.get()?.displayTextToSpeechInitialization()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentFreeSpeakingHeader(totalTasks: Int, completedTasks: Int) {
        activity.get()?.displayFreeSpeakingHeader(totalTasks, completedTasks)
    }

    override fun presentFreeSpeakingVoice(voiceName: String) {
        activity.get()?.displayFreeSpeakingVoice(voiceName)
    }

    override fun presentTasksUpdate(totalTasks: Int, completedTasks: Int, newCompletedTasks: List<FreeSpeakingTask>) {
        activity.get()?.displayTasksUpdate(totalTasks, completedTasks, newCompletedTasks)
    }

    override fun presentNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int) {
        activity.get()?.displayNormalHeader(partnerName, title, totalPhrasesCount)
    }

    override fun presentProgressUpdate(value: Int) {
        activity.get()?.displayProgressUpdate(value)
    }

    override fun presentMessages(messages: List<ChatMessageItem>) {
        activity.get()?.displayMessages(messages)
    }

    override fun presentNativeAudioAnimationPlay(slowMode: Boolean) {
        activity.get()?.displayNativeAudioAnimationPlay(slowMode)
    }

    override fun presentNativeAudioAnimationStop() {
        activity.get()?.displayNativeAudioAnimationStop()
    }

    override fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask?) {
        activity.get()?.bindUserInputControlsView(nextPhrase, currentTask)
    }

    override fun presentUserInputControlsView() {
        activity.get()?.displayUserInputControlsView()
    }

    override fun presentBottomPanelsHidden(withAnimation: Boolean) {
        activity.get()?.displayBottomPanelsHidden(withAnimation)
    }

    override fun presentUserIsSpeaking(isSpeaking: Boolean) {
        activity.get()?.displayUserIsSpeaking(isSpeaking)
    }

    override fun presentUserSpeechAmplitude(amplitude: Int) {
        activity.get()?.displayUserSpeechAmplitude(amplitude)
    }

    override fun presentRecordingFinished() {
        activity.get()?.displayRecordingFinished()
    }

    override fun presentRecognitionError() {
        activity.get()?.displayRecognitionError()
    }

    override fun presentRecognitionPhrase(textSource: String, indices: List<WordIndex>) {
        activity.get()?.displayRecognitionPhrase(textSource, indices)
    }

    override fun presentCleanText() {
        activity.get()?.displayCleanText()
    }

    override fun presentCleanTranscription(targetSymbols: List<String>) {
        activity.get()?.displayCleanTranscription(targetSymbols)
    }

    override fun showUserAnswerInProgressOverlay() {
        activity.get()?.showUserAnswerInProgressOverlay()
    }

    override fun hideUserAnswerInProgressOverlay() {
        activity.get()?.hideUserAnswerInProgressOverlay()
    }

    override fun presentPartnerIsTyping(withName: Boolean) {
        activity.get()?.displayPartnerIsTyping(withName)
    }

    override fun presentFinishView() {
        activity.get()?.displayFinishView()
    }

    override fun presentUserAudioPreview(filepath: String, showAudioButton: Boolean) {
        activity.get()?.displayUserAudioPreview(filepath, showAudioButton)
    }

    override fun presentReplayUserAudioButtonState(isPlaying: Boolean) {
        activity.get()?.displayReplayUserAudioButtonState(isPlaying)
    }

    override fun presentStartOverView() {
        activity.get()?.displayStartOverView()
    }

    override fun presentContinueChat() {
        activity.get()?.displayContinueChat()
    }

    override fun presentTryAgainView() {
        activity.get()?.displayTryAgainView()
    }

    override fun presentReadingChatRewardScreen(
        quality: Int,
        chatId: Int,
        challengeId: Int?,
        showGuidedSpeakingButton: Boolean
    ) {
        activity.get()?.displayReadingChatRewardScreen(quality, chatId, challengeId, showGuidedSpeakingButton)
    }

    override fun presentFreeSpeakingRewardScreen(
        score: Int,
        totalTasks: Int,
        completedTasks: Int,
        wordsSpoken: Int,
        nativeness: Int,
        level: String,
        available: Boolean
    ) {
        activity.get()?.displayFreeSpeakingRewardScreen(
            score,
            totalTasks,
            completedTasks,
            wordsSpoken,
            nativeness,
            level,
            available,
        )
    }

    override fun presentGuidedSpeakingRewardScreen(
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    ) {
        activity.get()?.displayGuidedSpeakingRewardScreen(score, phrasesCount, correctMeaning, correctGrammar)
    }

    override fun presentCongratulation() {
        activity.get()?.displayCongratulation()
    }

    override fun presentPhraseButtonsState(enabled: Boolean) {
        activity.get()?.displayPhraseButtonsState(enabled)
    }

    override fun presentStopPlayingAllRecordings() {
        activity.get()?.displayStopPlayingAllRecordings()
    }

    override fun presentStopPlayingAllRecordingsExcluding(excludingIndex: Int) {
        activity.get()?.displayStopPlayingAllRecordingsExcluding(excludingIndex)
    }

    override fun presentStopIntonationAudio() {
        activity.get()?.displayStopIntonationAudio()
    }

    override fun presentIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean) {
        activity.get()?.displayIssueReportModal(chatId, chatDifficulty, isFreeSpeaking)
    }

    override fun presentTranscriptionResult(result: ProcessedPronunciationResult) {
        activity.get()?.displayTranscriptionResult(result)
    }

    override fun presentLinkingResult(result: Boolean) {
        activity.get()?.displayLinkingResult(result)
    }

    override fun presentMessagesEnabledState(enabled: Boolean) {
        activity.get()?.displayMessagesEnabledState(enabled)
    }

    override fun presentWatchVideo(watchVideoId: Int, showFavorites: Boolean) {
        activity.get()?.displayWatchVideo(watchVideoId, showFavorites)
    }

    override fun presentCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed) {
        activity.get()?.displayCurrentPlaybackSpeed(speed)
    }

    override fun presentFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        translation: String,
        chatDifficulty: String,
        topicId: Int,
        speakerName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        activity.get()?.displayFavoritesScreen(
            phraseId,
            phraseText,
            translation,
            chatDifficulty,
            topicId,
            speakerName,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun presentIntonationResult(audioSource: String, imageSource: String) {
        activity.get()?.displayIntonationResult(audioSource, imageSource)
    }

    override fun presentUserIntonationPlayer(visible: Boolean) {
        activity.get()?.displayUserIntonationPlayer(visible)
    }

    override fun presentEmptyIntonationPlayers() {
        activity.get()?.displayEmptyIntonationPlayers()
    }

    override fun presentFreeSpeakingResult(
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>,
        nativeness: Nativeness,
        goalCompleted: Boolean
    ) {
        activity.get()?.displayFreeSpeakingResult(
            recognizedText,
            correctedText,
            improvedIndices,
            mistakeIndices,
            nativeness,
            goalCompleted,
        )
    }

    override fun presentGuidedSpeakingResult(
        targetText: String,
        correctMeaning: Boolean,
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>
    ) {
        activity.get()?.displayGuidedSpeakingResult(
            targetText,
            correctMeaning,
            recognizedText,
            correctedText,
            improvedIndices,
            mistakeIndices,
        )
    }

    override fun presentGrammarSuggestions(
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>
    ) {
        activity.get()?.displayGrammarSuggestions(
            recognizedText,
            correctedText,
            mistakeIndices,
            improvedIndices,
        )
    }

    override fun presentEmptyFreeSpeakingResult() {
        activity.get()?.displayEmptyFreeSpeakingResult()
    }

    override fun presentEmptyGuidedSpeakingResult(translationsEnabled: Boolean) {
        activity.get()?.displayEmptyGuidedSpeakingResult(translationsEnabled)
    }

    override fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean) {
        activity.get()?.updateGuidedSpeakingHintsAndButtons(translationsEnabled)
    }

    override fun presentRecordingProgressStart(duration: Long) {
        activity.get()?.displayRecordingProgressStart(duration)
    }

    override fun presentRecordingProgressStop() {
        activity.get()?.displayRecordingProgressStop()
    }

    override fun presentTextLengthLimitWarning() {
        activity.get()?.displayTextLengthLimitWarning()
    }

    override fun presentFreeSpeakingHint(visible: Boolean, hintText: String) {
        activity.get()?.displayFreeSpeakingHint(visible, hintText)
    }

    override fun presentFreeSpeakingHintSkeleton(visible: Boolean) {
        activity.get()?.displayFreeSpeakingHintSkeleton(visible)
    }

    override fun presentFreeSpeakingTranslationReady(itemIndex: Int) {
        activity.get()?.displayFreeSpeakingTranslationReady(itemIndex)
    }

    override fun presentShowAudioOnlyButton(showAudioOnly: Boolean) {
        activity.get()?.displayShowAudioOnlyButton(showAudioOnly)
    }

    override fun presentItemsShowAudioOnlyState() {
        activity.get()?.displayItemsShowAudioOnlyState()
    }

    override fun presentFreeSpeakingTooltips() {
        activity.get()?.displayFreeSpeakingTooltips()
    }

    override fun presentTryAgainTooltip(visible: Boolean) {
        activity.get()?.displayTryAgainTooltip(visible)
    }

    override fun presentTtsCompleted() {
        activity.get()?.displayTtsCompleted()
    }

    override fun presentRemoteTextToSpeech(ttsFile: File) {
        activity.get()?.displayRemoteTextToSpeech(ttsFile)
    }

    override fun presentLocalTextToSpeech(text: String) {
        activity.get()?.displayLocalTextToSpeech(text)
    }

    override fun presentTextToSpeechStop() {
        activity.get()?.displayTextToSpeechStop()
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun presentLanguagesScreen() {
        activity.get()?.displayLanguagesScreen()
    }

    override fun presentRecognitionModel(visible: Boolean, type: String) {
        activity.get()?.displayRecognitionModel(visible, type)
    }
}
