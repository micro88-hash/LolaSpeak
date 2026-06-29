package com.lolaspeak.lolaspeak.modules.chatpractice.presenter;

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

/* compiled from: ChatPracticePresenterInput.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J&\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\nH&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0007H&J\b\u0010\u001e\u001a\u00020\u0003H&J\u001a\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H&J\b\u0010#\u001a\u00020\u0003H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0007H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0007H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\nH&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\u001e\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0011H&J\b\u00100\u001a\u00020\u0003H&J\u0016\u00101\u001a\u00020\u00032\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&J\u0010\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0007H&J\b\u00107\u001a\u00020\u0003H&J\u0018\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u0007H&J\u0010\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0007H&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&J/\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010\n2\u0006\u0010D\u001a\u00020\u0007H&¢\u0006\u0002\u0010EJ@\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u0007H&J(\u0010L\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\n2\u0006\u0010O\u001a\u00020\nH&J\b\u0010P\u001a\u00020\u0003H&J\u0010\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0007H&J\b\u0010S\u001a\u00020\u0003H&J\u0010\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\nH&J\b\u0010V\u001a\u00020\u0003H&J \u0010W\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u0007H&J\u0010\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\\H&J\u0010\u0010]\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0007H&J\u0010\u0010^\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0007H&J\u0018\u0010_\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u0007H&J\u0010\u0010b\u001a\u00020\u00032\u0006\u0010c\u001a\u00020dH&JH\u0010e\u001a\u00020\u00032\u0006\u0010f\u001a\u00020\n2\u0006\u0010g\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\n2\u0006\u0010j\u001a\u00020\u000e2\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\nH&J\u0018\u0010n\u001a\u00020\u00032\u0006\u0010o\u001a\u00020\u000e2\u0006\u0010p\u001a\u00020\u000eH&J\u0010\u0010q\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010r\u001a\u00020\u0003H&JF\u0010s\u001a\u00020\u00032\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u000e2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020/0\u00112\f\u0010w\u001a\b\u0012\u0004\u0012\u00020/0\u00112\b\u0010I\u001a\u0004\u0018\u00010x2\u0006\u0010y\u001a\u00020\u0007H&JD\u0010z\u001a\u00020\u00032\u0006\u0010{\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u000e2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020/0\u00112\f\u0010w\u001a\b\u0012\u0004\u0012\u00020/0\u0011H&J4\u0010|\u001a\u00020\u00032\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u000e2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020/0\u00112\f\u0010v\u001a\b\u0012\u0004\u0012\u00020/0\u0011H&J\b\u0010}\u001a\u00020\u0003H&J\u0010\u0010~\u001a\u00020\u00032\u0006\u0010\u007f\u001a\u00020\u0007H&J\u0011\u0010\u0080\u0001\u001a\u00020\u00032\u0006\u0010\u007f\u001a\u00020\u0007H&J\u0013\u0010\u0081\u0001\u001a\u00020\u00032\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H&J\t\u0010\u0084\u0001\u001a\u00020\u0003H&J\t\u0010\u0085\u0001\u001a\u00020\u0003H&J\u001a\u0010\u0086\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u0087\u0001\u001a\u00020\u000eH&J\u0011\u0010\u0088\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0089\u0001\u001a\u00020\u00032\u0007\u0010\u008a\u0001\u001a\u00020\nH&J\u0012\u0010\u008b\u0001\u001a\u00020\u00032\u0007\u0010\u008c\u0001\u001a\u00020\u0007H&J\t\u0010\u008d\u0001\u001a\u00020\u0003H&J\t\u0010\u008e\u0001\u001a\u00020\u0003H&J\u0011\u0010\u008f\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\t\u0010\u0090\u0001\u001a\u00020\u0003H&J\u0013\u0010\u0091\u0001\u001a\u00020\u00032\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H&J\u0012\u0010\u0094\u0001\u001a\u00020\u00032\u0007\u0010\u0095\u0001\u001a\u00020\u000eH&J\t\u0010\u0096\u0001\u001a\u00020\u0003H&J\t\u0010\u0097\u0001\u001a\u00020\u0003H&J\t\u0010\u0098\u0001\u001a\u00020\u0003H&J\u001a\u0010\u0099\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u009a\u0001\u001a\u00020\u000eH&¨\u0006\u009b\u0001À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/presenter/ChatPracticePresenterInput;", "", "close", "", "presentTextToSpeechInitialization", "presentLoaderState", "visible", "", "presentFreeSpeakingHeader", "totalTasks", "", "completedTasks", "presentFreeSpeakingVoice", "voiceName", "", "presentTasksUpdate", "newCompletedTasks", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "presentNormalHeader", "partnerName", "title", "totalPhrasesCount", "presentProgressUpdate", "value", "presentMessages", "messages", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "presentNativeAudioAnimationPlay", "slowMode", "presentNativeAudioAnimationStop", "bindUserInputControlsView", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "currentTask", "presentUserInputControlsView", "presentBottomPanelsHidden", "withAnimation", "presentUserIsSpeaking", "isSpeaking", "presentUserSpeechAmplitude", "amplitude", "presentRecordingFinished", "presentRecognitionError", "presentRecognitionPhrase", "textSource", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentCleanText", "presentCleanTranscription", "targetSymbols", "showUserAnswerInProgressOverlay", "hideUserAnswerInProgressOverlay", "presentPartnerIsTyping", "withName", "presentFinishView", "presentUserAudioPreview", "filepath", "showAudioButton", "presentReplayUserAudioButtonState", "isPlaying", "presentStartOverView", "presentContinueChat", "presentTryAgainView", "presentReadingChatRewardScreen", "quality", "chatId", "challengeId", "showGuidedSpeakingButton", "(IILjava/lang/Integer;Z)V", "presentFreeSpeakingRewardScreen", "score", "wordsSpoken", "nativeness", "level", "available", "presentGuidedSpeakingRewardScreen", "phrasesCount", "correctMeaning", "correctGrammar", "presentCongratulation", "presentPhraseButtonsState", "enabled", "presentStopPlayingAllRecordings", "presentStopPlayingAllRecordingsExcluding", "excludingIndex", "presentStopIntonationAudio", "presentIssueReportModal", "chatDifficulty", "isFreeSpeaking", "presentTranscriptionResult", "result", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "presentLinkingResult", "presentMessagesEnabledState", "presentWatchVideo", "watchVideoId", "showFavorites", "presentCurrentPlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "presentFavoritesScreen", "phraseId", "phraseText", "translation", "topicId", "speakerName", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentIntonationResult", "audioSource", "imageSource", "presentUserIntonationPlayer", "presentEmptyIntonationPlayers", "presentFreeSpeakingResult", "recognizedText", "correctedText", "improvedIndices", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "goalCompleted", "presentGuidedSpeakingResult", "targetText", "presentGrammarSuggestions", "presentEmptyFreeSpeakingResult", "presentEmptyGuidedSpeakingResult", "translationsEnabled", "updateGuidedSpeakingHintsAndButtons", "presentRecordingProgressStart", "duration", "", "presentRecordingProgressStop", "presentTextLengthLimitWarning", "presentFreeSpeakingHint", "hintText", "presentFreeSpeakingHintSkeleton", "presentFreeSpeakingTranslationReady", "itemIndex", "presentShowAudioOnlyButton", "showAudioOnly", "presentItemsShowAudioOnlyState", "presentFreeSpeakingTooltips", "presentTryAgainTooltip", "presentTtsCompleted", "presentRemoteTextToSpeech", "ttsFile", "Ljava/io/File;", "presentLocalTextToSpeech", "text", "presentTextToSpeechStop", "presentWordsCollectionSelector", "presentLanguagesScreen", "presentRecognitionModel", "type", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChatPracticePresenterInput {
    void bindUserInputControlsView(NextPhraseItem nextPhrase, FreeSpeakingTask currentTask);

    void close();

    void hideUserAnswerInProgressOverlay();

    void presentBottomPanelsHidden(boolean withAnimation);

    void presentCleanText();

    void presentCleanTranscription(List<String> targetSymbols);

    void presentCongratulation();

    void presentContinueChat();

    void presentCurrentPlaybackSpeed(ChatMessagePlaybackSpeed speed);

    void presentEmptyFreeSpeakingResult();

    void presentEmptyGuidedSpeakingResult(boolean translationsEnabled);

    void presentEmptyIntonationPlayers();

    void presentFavoritesScreen(int phraseId, String phraseText, String translation, String chatDifficulty, int topicId, String speakerName, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void presentFinishView();

    void presentFreeSpeakingHeader(int totalTasks, int completedTasks);

    void presentFreeSpeakingHint(boolean visible, String hintText);

    void presentFreeSpeakingHintSkeleton(boolean visible);

    void presentFreeSpeakingResult(String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices, GrammarResult.Nativeness nativeness, boolean goalCompleted);

    void presentFreeSpeakingRewardScreen(int score, int totalTasks, int completedTasks, int wordsSpoken, int nativeness, String level, boolean available);

    void presentFreeSpeakingTooltips();

    void presentFreeSpeakingTranslationReady(int itemIndex);

    void presentFreeSpeakingVoice(String voiceName);

    void presentGrammarSuggestions(String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices);

    void presentGuidedSpeakingResult(String targetText, boolean correctMeaning, String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices);

    void presentGuidedSpeakingRewardScreen(int score, int phrasesCount, int correctMeaning, int correctGrammar);

    void presentIntonationResult(String audioSource, String imageSource);

    void presentIssueReportModal(int chatId, String chatDifficulty, boolean isFreeSpeaking);

    void presentItemsShowAudioOnlyState();

    void presentLanguagesScreen();

    void presentLinkingResult(boolean result);

    void presentLoaderState(boolean visible);

    void presentLocalTextToSpeech(String text);

    void presentMessages(List<ChatMessageItem> messages);

    void presentMessagesEnabledState(boolean enabled);

    void presentNativeAudioAnimationPlay(boolean slowMode);

    void presentNativeAudioAnimationStop();

    void presentNormalHeader(String partnerName, String title, int totalPhrasesCount);

    void presentPartnerIsTyping(boolean withName);

    void presentPhraseButtonsState(boolean enabled);

    void presentProgressUpdate(int value);

    void presentReadingChatRewardScreen(int quality, int chatId, Integer challengeId, boolean showGuidedSpeakingButton);

    void presentRecognitionError();

    void presentRecognitionModel(boolean visible, String type);

    void presentRecognitionPhrase(String textSource, List<WordIndex> indices);

    void presentRecordingFinished();

    void presentRecordingProgressStart(long duration);

    void presentRecordingProgressStop();

    void presentRemoteTextToSpeech(File ttsFile);

    void presentReplayUserAudioButtonState(boolean isPlaying);

    void presentShowAudioOnlyButton(boolean showAudioOnly);

    void presentStartOverView();

    void presentStopIntonationAudio();

    void presentStopPlayingAllRecordings();

    void presentStopPlayingAllRecordingsExcluding(int excludingIndex);

    void presentTasksUpdate(int totalTasks, int completedTasks, List<FreeSpeakingTask> newCompletedTasks);

    void presentTextLengthLimitWarning();

    void presentTextToSpeechInitialization();

    void presentTextToSpeechStop();

    void presentTranscriptionResult(ProcessedPronunciationResult result);

    void presentTryAgainTooltip(boolean visible);

    void presentTryAgainView();

    void presentTtsCompleted();

    void presentUserAudioPreview(String filepath, boolean showAudioButton);

    void presentUserInputControlsView();

    void presentUserIntonationPlayer(boolean visible);

    void presentUserIsSpeaking(boolean isSpeaking);

    void presentUserSpeechAmplitude(int amplitude);

    void presentWatchVideo(int watchVideoId, boolean showFavorites);

    void presentWordsCollectionSelector();

    void showUserAnswerInProgressOverlay();

    void updateGuidedSpeakingHintsAndButtons(boolean translationsEnabled);
}
