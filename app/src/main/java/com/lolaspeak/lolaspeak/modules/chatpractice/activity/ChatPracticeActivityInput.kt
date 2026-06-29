package com.lolaspeak.lolaspeak.modules.chatpractice.activity;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ChatPracticeActivityInput.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J&\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\nH&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011H&J\u001a\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H&J\b\u0010 \u001a\u00020\u0003H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0007H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0007H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\nH&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\u001e\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0011H&J\b\u0010-\u001a\u00020\u0003H&J\u0016\u0010.\u001a\u00020\u00032\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H&J\b\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0003H&J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0007H&J\b\u00104\u001a\u00020\u0003H&J\u0018\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u0007H&J\u0010\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0007H&J\b\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J/\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010\n2\u0006\u0010A\u001a\u00020\u0007H&¢\u0006\u0002\u0010BJ@\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u0007H&J(\u0010I\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\n2\u0006\u0010J\u001a\u00020\n2\u0006\u0010K\u001a\u00020\n2\u0006\u0010L\u001a\u00020\nH&J\b\u0010M\u001a\u00020\u0003H&J\u0010\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0007H&J\b\u0010P\u001a\u00020\u0003H&J\u0010\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0007H&J\b\u0010S\u001a\u00020\u0003H&J\u0010\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\nH&J\b\u0010V\u001a\u00020\u0003H&J \u0010W\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u0007H&J\u0010\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\\H&J\u0010\u0010]\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0007H&J\u0010\u0010^\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0007H&J\u0018\u0010_\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u0007H&J\u0010\u0010b\u001a\u00020\u00032\u0006\u0010c\u001a\u00020dH&JH\u0010e\u001a\u00020\u00032\u0006\u0010f\u001a\u00020\n2\u0006\u0010g\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\n2\u0006\u0010j\u001a\u00020\u000e2\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\nH&J\u0018\u0010n\u001a\u00020\u00032\u0006\u0010o\u001a\u00020\u000e2\u0006\u0010p\u001a\u00020\u000eH&J\u0010\u0010q\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010r\u001a\u00020\u0003H&JF\u0010s\u001a\u00020\u00032\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u000e2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020,0\u00112\f\u0010w\u001a\b\u0012\u0004\u0012\u00020,0\u00112\b\u0010F\u001a\u0004\u0018\u00010x2\u0006\u0010y\u001a\u00020\u0007H&JD\u0010z\u001a\u00020\u00032\u0006\u0010{\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u000e2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020,0\u00112\f\u0010w\u001a\b\u0012\u0004\u0012\u00020,0\u0011H&J4\u0010|\u001a\u00020\u00032\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u000e2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020,0\u00112\f\u0010v\u001a\b\u0012\u0004\u0012\u00020,0\u0011H&J\b\u0010}\u001a\u00020\u0003H&J\u0010\u0010~\u001a\u00020\u00032\u0006\u0010\u007f\u001a\u00020\u0007H&J\u0011\u0010\u0080\u0001\u001a\u00020\u00032\u0006\u0010\u007f\u001a\u00020\u0007H&J\u0013\u0010\u0081\u0001\u001a\u00020\u00032\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H&J\t\u0010\u0084\u0001\u001a\u00020\u0003H&J\t\u0010\u0085\u0001\u001a\u00020\u0003H&J\u001a\u0010\u0086\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u0087\u0001\u001a\u00020\u000eH&J\u0011\u0010\u0088\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0089\u0001\u001a\u00020\u00032\u0007\u0010\u008a\u0001\u001a\u00020\nH&J\u0012\u0010\u008b\u0001\u001a\u00020\u00032\u0007\u0010\u008c\u0001\u001a\u00020\u0007H&J\t\u0010\u008d\u0001\u001a\u00020\u0003H&J\t\u0010\u008e\u0001\u001a\u00020\u0003H&J\u0011\u0010\u008f\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\t\u0010\u0090\u0001\u001a\u00020\u0003H&J\u0013\u0010\u0091\u0001\u001a\u00020\u00032\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H&J\u0012\u0010\u0094\u0001\u001a\u00020\u00032\u0007\u0010\u0095\u0001\u001a\u00020\u000eH&J\t\u0010\u0096\u0001\u001a\u00020\u0003H&J\t\u0010\u0097\u0001\u001a\u00020\u0003H&J\t\u0010\u0098\u0001\u001a\u00020\u0003H&J\u001a\u0010\u0099\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u009a\u0001\u001a\u00020\u000eH&¨\u0006\u009b\u0001À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivityInput;", "", "close", "", "displayTextToSpeechInitialization", "displayLoaderState", "visible", "", "displayFreeSpeakingHeader", "totalTasks", "", "completedTasks", "displayFreeSpeakingVoice", "voiceName", "", "displayTasksUpdate", "newCompletedTasks", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "displayNormalHeader", "partnerName", "title", "totalPhrasesCount", "displayProgressUpdate", "value", "displayMessages", "messages", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "bindUserInputControlsView", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "currentTask", "displayUserInputControlsView", "displayBottomPanelsHidden", "withAnimation", "displayUserIsSpeaking", "isSpeaking", "displayUserSpeechAmplitude", "amplitude", "displayRecordingFinished", "displayRecognitionError", "displayRecognitionPhrase", "textSource", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displayCleanText", "displayCleanTranscription", "targetSymbols", "showUserAnswerInProgressOverlay", "hideUserAnswerInProgressOverlay", "displayPartnerIsTyping", "withName", "displayFinishView", "displayUserAudioPreview", "filepath", "showAudioButton", "displayReplayUserAudioButtonState", "isPlaying", "displayStartOverView", "displayContinueChat", "displayTryAgainView", "displayReadingChatRewardScreen", "quality", "chatId", "challengeId", "showGuidedSpeakingButton", "(IILjava/lang/Integer;Z)V", "displayFreeSpeakingRewardScreen", "score", "wordsSpoken", "nativeness", "level", "available", "displayGuidedSpeakingRewardScreen", "phrasesCount", "correctMeaning", "correctGrammar", "displayCongratulation", "displayNativeAudioAnimationPlay", "slowMode", "displayNativeAudioAnimationStop", "displayPhraseButtonsState", "enabled", "displayStopPlayingAllRecordings", "displayStopPlayingAllRecordingsExcluding", "excludingIndex", "displayStopIntonationAudio", "displayIssueReportModal", "chatDifficulty", "isFreeSpeaking", "displayTranscriptionResult", "result", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "displayLinkingResult", "displayMessagesEnabledState", "displayWatchVideo", "watchVideoId", "showFavorites", "displayCurrentPlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "displayFavoritesScreen", "phraseId", "phraseText", "translation", "topicId", "speakerName", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayIntonationResult", "audioSource", "imageSource", "displayUserIntonationPlayer", "displayEmptyIntonationPlayers", "displayFreeSpeakingResult", "recognizedText", "correctedText", "improvedIndices", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "goalCompleted", "displayGuidedSpeakingResult", "targetText", "displayGrammarSuggestions", "displayEmptyFreeSpeakingResult", "displayEmptyGuidedSpeakingResult", "translationsEnabled", "updateGuidedSpeakingHintsAndButtons", "displayRecordingProgressStart", "duration", "", "displayRecordingProgressStop", "displayTextLengthLimitWarning", "displayFreeSpeakingHint", "hintText", "displayFreeSpeakingHintSkeleton", "displayFreeSpeakingTranslationReady", "itemIndex", "displayShowAudioOnlyButton", "showAudioOnly", "displayItemsShowAudioOnlyState", "displayFreeSpeakingTooltips", "displayTryAgainTooltip", "displayTtsCompleted", "displayRemoteTextToSpeech", "ttsFile", "Ljava/io/File;", "displayLocalTextToSpeech", "text", "displayTextToSpeechStop", "displayWordsCollectionSelector", "displayLanguagesScreen", "displayRecognitionModel", "type", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChatPracticeActivityInput {
    void bindUserInputControlsView(NextPhraseItem nextPhrase, FreeSpeakingTask currentTask);

    void close();

    void displayBottomPanelsHidden(boolean withAnimation);

    void displayCleanText();

    void displayCleanTranscription(List<String> targetSymbols);

    void displayCongratulation();

    void displayContinueChat();

    void displayCurrentPlaybackSpeed(ChatMessagePlaybackSpeed speed);

    void displayEmptyFreeSpeakingResult();

    void displayEmptyGuidedSpeakingResult(boolean translationsEnabled);

    void displayEmptyIntonationPlayers();

    void displayFavoritesScreen(int phraseId, String phraseText, String translation, String chatDifficulty, int topicId, String speakerName, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void displayFinishView();

    void displayFreeSpeakingHeader(int totalTasks, int completedTasks);

    void displayFreeSpeakingHint(boolean visible, String hintText);

    void displayFreeSpeakingHintSkeleton(boolean visible);

    void displayFreeSpeakingResult(String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices, GrammarResult.Nativeness nativeness, boolean goalCompleted);

    void displayFreeSpeakingRewardScreen(int score, int totalTasks, int completedTasks, int wordsSpoken, int nativeness, String level, boolean available);

    void displayFreeSpeakingTooltips();

    void displayFreeSpeakingTranslationReady(int itemIndex);

    void displayFreeSpeakingVoice(String voiceName);

    void displayGrammarSuggestions(String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices);

    void displayGuidedSpeakingResult(String targetText, boolean correctMeaning, String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices);

    void displayGuidedSpeakingRewardScreen(int score, int phrasesCount, int correctMeaning, int correctGrammar);

    void displayIntonationResult(String audioSource, String imageSource);

    void displayIssueReportModal(int chatId, String chatDifficulty, boolean isFreeSpeaking);

    void displayItemsShowAudioOnlyState();

    void displayLanguagesScreen();

    void displayLinkingResult(boolean result);

    void displayLoaderState(boolean visible);

    void displayLocalTextToSpeech(String text);

    void displayMessages(List<ChatMessageItem> messages);

    void displayMessagesEnabledState(boolean enabled);

    void displayNativeAudioAnimationPlay(boolean slowMode);

    void displayNativeAudioAnimationStop();

    void displayNormalHeader(String partnerName, String title, int totalPhrasesCount);

    void displayPartnerIsTyping(boolean withName);

    void displayPhraseButtonsState(boolean enabled);

    void displayProgressUpdate(int value);

    void displayReadingChatRewardScreen(int quality, int chatId, Integer challengeId, boolean showGuidedSpeakingButton);

    void displayRecognitionError();

    void displayRecognitionModel(boolean visible, String type);

    void displayRecognitionPhrase(String textSource, List<WordIndex> indices);

    void displayRecordingFinished();

    void displayRecordingProgressStart(long duration);

    void displayRecordingProgressStop();

    void displayRemoteTextToSpeech(File ttsFile);

    void displayReplayUserAudioButtonState(boolean isPlaying);

    void displayShowAudioOnlyButton(boolean showAudioOnly);

    void displayStartOverView();

    void displayStopIntonationAudio();

    void displayStopPlayingAllRecordings();

    void displayStopPlayingAllRecordingsExcluding(int excludingIndex);

    void displayTasksUpdate(int totalTasks, int completedTasks, List<FreeSpeakingTask> newCompletedTasks);

    void displayTextLengthLimitWarning();

    void displayTextToSpeechInitialization();

    void displayTextToSpeechStop();

    void displayTranscriptionResult(ProcessedPronunciationResult result);

    void displayTryAgainTooltip(boolean visible);

    void displayTryAgainView();

    void displayTtsCompleted();

    void displayUserAudioPreview(String filepath, boolean showAudioButton);

    void displayUserInputControlsView();

    void displayUserIntonationPlayer(boolean visible);

    void displayUserIsSpeaking(boolean isSpeaking);

    void displayUserSpeechAmplitude(int amplitude);

    void displayWatchVideo(int watchVideoId, boolean showFavorites);

    void displayWordsCollectionSelector();

    void hideUserAnswerInProgressOverlay();

    void showUserAnswerInProgressOverlay();

    void updateGuidedSpeakingHintsAndButtons(boolean translationsEnabled);
}
