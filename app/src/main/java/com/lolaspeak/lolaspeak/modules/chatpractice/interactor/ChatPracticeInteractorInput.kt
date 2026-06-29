package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ChatPracticeInteractorInput.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u001eH&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H&J\b\u0010'\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001eH&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\b\u0010.\u001a\u00020\u0003H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\fH&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\fH&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&J\u0010\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u001eH&J\b\u00107\u001a\u00020\u0003H&J\b\u00108\u001a\u00020\u0003H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\b\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\tH&J\b\u0010?\u001a\u00020\u0003H&¨\u0006@À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/interactor/ChatPracticeInteractorInput;", "", "close", "", "checkSecondLanguage", "initialize", "textToSpeechInitializationComplete", "availableVoiceNames", "", "", "toggleNativeAudio", "slowMode", "", "stopNativeAudio", "toggleUserAudio", "stopUserAudio", "notifyMessagePlaybackCompleted", "startUserAnswer", "finishUserAnswer", "cancelUserAnswer", "sendUserAnswer", "onDestroy", "startOverFromReward", "startGuidedSpeakingFromReward", "startOverClicked", "requestContinueChat", "requireRewardScreen", "reportIssue", "onMessageVideoPlay", "itemIndex", "", "closeClicked", "onNextPhraseTranslationClicked", "checkAutoplayItem", "openWatchVideo", "watchVideoId", "saveMessagePlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "onUserAnswerFavoritesClicked", "onChatMessageFavoritesClicked", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "onChatMessageGrammarClicked", "onUserAnswerGrammarClicked", "requestPhraseButtonsState", "enabled", "requestBottomPanelsHidden", "withAnimation", "requestContinueMessage", "requestStopPlayingAllRecordings", "requestStopPlayingAllRecordingsExcluding", "excludingIndex", "requestStopIntonationAudio", "onFreeSpeakingHintClicked", "onTranslationRequested", "requestShowAudioOnlyChange", "checkFreeSpeakingTooltips", "requestTtsCompleted", "requestTextToSpeechPlay", "text", "requestTextToSpeechStop", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChatPracticeInteractorInput {
    void cancelUserAnswer();

    void checkAutoplayItem();

    void checkFreeSpeakingTooltips();

    void checkSecondLanguage();

    void close();

    void closeClicked();

    void finishUserAnswer();

    void initialize();

    void notifyMessagePlaybackCompleted();

    void onChatMessageFavoritesClicked(int itemIndex);

    void onChatMessageGrammarClicked(int itemIndex);

    void onDestroy();

    void onFreeSpeakingHintClicked();

    void onMessageVideoPlay(int itemIndex);

    void onNextPhraseTranslationClicked();

    void onTranslationRequested(int itemIndex);

    void onUserAnswerFavoritesClicked();

    void onUserAnswerGrammarClicked();

    void openWatchVideo(int watchVideoId);

    void reportIssue();

    void requestBottomPanelsHidden(boolean withAnimation);

    void requestContinueChat();

    void requestContinueMessage();

    void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void requestPhraseButtonsState(boolean enabled);

    void requestShowAudioOnlyChange();

    void requestStopIntonationAudio();

    void requestStopPlayingAllRecordings();

    void requestStopPlayingAllRecordingsExcluding(int excludingIndex);

    void requestTextToSpeechPlay(String text);

    void requestTextToSpeechStop();

    void requestTtsCompleted();

    void requireRewardScreen();

    void saveMessagePlaybackSpeed(ChatMessagePlaybackSpeed speed);

    void sendUserAnswer();

    void startGuidedSpeakingFromReward();

    void startOverClicked();

    void startOverFromReward();

    void startUserAnswer();

    void stopNativeAudio();

    void stopUserAudio();

    void textToSpeechInitializationComplete(List<String> availableVoiceNames);

    void toggleNativeAudio(boolean slowMode);

    void toggleUserAudio();
}
