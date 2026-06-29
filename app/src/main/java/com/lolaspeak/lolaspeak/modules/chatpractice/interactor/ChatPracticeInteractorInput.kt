package com.lolaspeak.lolaspeak.modules.chatpractice.interactor

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import java.util.List
interface ChatPracticeInteractorInput {

    fun cancelUserAnswer(): Unit
    fun checkAutoplayItem(): Unit
    fun checkFreeSpeakingTooltips(): Unit
    fun checkSecondLanguage(): Unit
    fun close(): Unit
    fun closeClicked(): Unit
    fun finishUserAnswer(): Unit
    fun initialize(): Unit
    fun notifyMessagePlaybackCompleted(): Unit
    fun onChatMessageFavoritesClicked(itemIndex: Int): Unit
    fun onChatMessageGrammarClicked(itemIndex: Int): Unit
    fun onDestroy(): Unit
    fun onFreeSpeakingHintClicked(): Unit
    fun onMessageVideoPlay(itemIndex: Int): Unit
    fun onNextPhraseTranslationClicked(): Unit
    fun onTranslationRequested(itemIndex: Int): Unit
    fun onUserAnswerFavoritesClicked(): Unit
    fun onUserAnswerGrammarClicked(): Unit
    fun openWatchVideo(watchVideoId: Int): Unit
    fun reportIssue(): Unit
    fun requestBottomPanelsHidden(withAnimation: Boolean): Unit
    fun requestContinueChat(): Unit
    fun requestContinueMessage(): Unit
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun requestPhraseButtonsState(enabled: Boolean): Unit
    fun requestShowAudioOnlyChange(): Unit
    fun requestStopIntonationAudio(): Unit
    fun requestStopPlayingAllRecordings(): Unit
    fun requestStopPlayingAllRecordingsExcluding(excludingIndex: Int): Unit
    fun requestTextToSpeechPlay(text: String): Unit
    fun requestTextToSpeechStop(): Unit
    fun requestTtsCompleted(): Unit
    fun requireRewardScreen(): Unit
    fun saveMessagePlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit
    fun sendUserAnswer(): Unit
    fun startGuidedSpeakingFromReward(): Unit
    fun startOverClicked(): Unit
    fun startOverFromReward(): Unit
    fun startUserAnswer(): Unit
    fun stopNativeAudio(): Unit
    fun stopUserAudio(): Unit
    fun textToSpeechInitializationComplete(availableVoiceNames: List<String>): Unit
    fun toggleNativeAudio(slowMode: Boolean): Unit
    fun toggleUserAudio(): Unit
}
