package com.lolaspeak.lolaspeak.modules.chatpractice.presenter;

import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPracticePresenter.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J \u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J\u0016\u0010\u001e\u001a\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0016H\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\fH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u001a\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010(\u001a\u00020\bH\u0016J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\fH\u0016J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\fH\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u000fH\u0016J\b\u0010/\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\bH\u0016J\u001e\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00132\f\u00103\u001a\b\u0012\u0004\u0012\u0002040\u0016H\u0016J\b\u00105\u001a\u00020\bH\u0016J\u0016\u00106\u001a\u00020\b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016H\u0016J\b\u00108\u001a\u00020\bH\u0016J\b\u00109\u001a\u00020\bH\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\fH\u0016J\b\u0010<\u001a\u00020\bH\u0016J\u0018\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\fH\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020\fH\u0016J\b\u0010B\u001a\u00020\bH\u0016J\b\u0010C\u001a\u00020\bH\u0016J\b\u0010D\u001a\u00020\bH\u0016J/\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u000f2\b\u0010H\u001a\u0004\u0018\u00010\u000f2\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0002\u0010JJ@\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\fH\u0016J(\u0010Q\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000fH\u0016J\b\u0010U\u001a\u00020\bH\u0016J\u0010\u0010V\u001a\u00020\b2\u0006\u0010W\u001a\u00020\fH\u0016J\b\u0010X\u001a\u00020\bH\u0016J\u0010\u0010Y\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\u000fH\u0016J\b\u0010[\u001a\u00020\bH\u0016J \u0010\\\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\fH\u0016J\u0010\u0010_\u001a\u00020\b2\u0006\u0010`\u001a\u00020aH\u0016J\u0010\u0010b\u001a\u00020\b2\u0006\u0010`\u001a\u00020\fH\u0016J\u0010\u0010c\u001a\u00020\b2\u0006\u0010W\u001a\u00020\fH\u0016J\u0018\u0010d\u001a\u00020\b2\u0006\u0010e\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\fH\u0016J\u0010\u0010g\u001a\u00020\b2\u0006\u0010h\u001a\u00020iH\u0016JH\u0010j\u001a\u00020\b2\u0006\u0010k\u001a\u00020\u000f2\u0006\u0010l\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00132\u0006\u0010n\u001a\u00020\u000f2\u0006\u0010o\u001a\u00020\u00132\u0006\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020\u000fH\u0016J\u0018\u0010s\u001a\u00020\b2\u0006\u0010t\u001a\u00020\u00132\u0006\u0010u\u001a\u00020\u0013H\u0016J\u0010\u0010v\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010w\u001a\u00020\bH\u0016JF\u0010x\u001a\u00020\b2\u0006\u0010y\u001a\u00020\u00132\u0006\u0010z\u001a\u00020\u00132\f\u0010{\u001a\b\u0012\u0004\u0012\u0002040\u00162\f\u0010|\u001a\b\u0012\u0004\u0012\u0002040\u00162\b\u0010N\u001a\u0004\u0018\u00010}2\u0006\u0010~\u001a\u00020\fH\u0016JE\u0010\u007f\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\f2\u0006\u0010y\u001a\u00020\u00132\u0006\u0010z\u001a\u00020\u00132\f\u0010{\u001a\b\u0012\u0004\u0012\u0002040\u00162\f\u0010|\u001a\b\u0012\u0004\u0012\u0002040\u0016H\u0016J5\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010y\u001a\u00020\u00132\u0006\u0010z\u001a\u00020\u00132\f\u0010|\u001a\b\u0012\u0004\u0012\u0002040\u00162\f\u0010{\u001a\b\u0012\u0004\u0012\u0002040\u0016H\u0016J\t\u0010\u0082\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0083\u0001\u001a\u00020\b2\u0007\u0010\u0084\u0001\u001a\u00020\fH\u0016J\u0012\u0010\u0085\u0001\u001a\u00020\b2\u0007\u0010\u0084\u0001\u001a\u00020\fH\u0016J\u0013\u0010\u0086\u0001\u001a\u00020\b2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0016J\t\u0010\u0089\u0001\u001a\u00020\bH\u0016J\t\u0010\u008a\u0001\u001a\u00020\bH\u0016J\u001a\u0010\u008b\u0001\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020\u0013H\u0016J\u0011\u0010\u008d\u0001\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\u008e\u0001\u001a\u00020\b2\u0007\u0010\u008f\u0001\u001a\u00020\u000fH\u0016J\u0012\u0010\u0090\u0001\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u00020\fH\u0016J\t\u0010\u0092\u0001\u001a\u00020\bH\u0016J\t\u0010\u0093\u0001\u001a\u00020\bH\u0016J\u0011\u0010\u0094\u0001\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\u0095\u0001\u001a\u00020\bH\u0016J\u0013\u0010\u0096\u0001\u001a\u00020\b2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0016J\u0012\u0010\u0099\u0001\u001a\u00020\b2\u0007\u0010\u009a\u0001\u001a\u00020\u0013H\u0016J\t\u0010\u009b\u0001\u001a\u00020\bH\u0016J\t\u0010\u009c\u0001\u001a\u00020\bH\u0016J\t\u0010\u009d\u0001\u001a\u00020\bH\u0016J\u001a\u0010\u009e\u0001\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010\u009f\u0001\u001a\u00020\u0013H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 \u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/presenter/ChatPracticePresenter;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/presenter/ChatPracticePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentTextToSpeechInitialization", "presentLoaderState", "visible", "", "presentFreeSpeakingHeader", "totalTasks", "", "completedTasks", "presentFreeSpeakingVoice", "voiceName", "", "presentTasksUpdate", "newCompletedTasks", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "presentNormalHeader", "partnerName", "title", "totalPhrasesCount", "presentProgressUpdate", "value", "presentMessages", "messages", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "presentNativeAudioAnimationPlay", "slowMode", "presentNativeAudioAnimationStop", "bindUserInputControlsView", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "currentTask", "presentUserInputControlsView", "presentBottomPanelsHidden", "withAnimation", "presentUserIsSpeaking", "isSpeaking", "presentUserSpeechAmplitude", "amplitude", "presentRecordingFinished", "presentRecognitionError", "presentRecognitionPhrase", "textSource", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentCleanText", "presentCleanTranscription", "targetSymbols", "showUserAnswerInProgressOverlay", "hideUserAnswerInProgressOverlay", "presentPartnerIsTyping", "withName", "presentFinishView", "presentUserAudioPreview", "filepath", "showAudioButton", "presentReplayUserAudioButtonState", "isPlaying", "presentStartOverView", "presentContinueChat", "presentTryAgainView", "presentReadingChatRewardScreen", "quality", "chatId", "challengeId", "showGuidedSpeakingButton", "(IILjava/lang/Integer;Z)V", "presentFreeSpeakingRewardScreen", "score", "wordsSpoken", "nativeness", "level", "available", "presentGuidedSpeakingRewardScreen", "phrasesCount", "correctMeaning", "correctGrammar", "presentCongratulation", "presentPhraseButtonsState", "enabled", "presentStopPlayingAllRecordings", "presentStopPlayingAllRecordingsExcluding", "excludingIndex", "presentStopIntonationAudio", "presentIssueReportModal", "chatDifficulty", "isFreeSpeaking", "presentTranscriptionResult", "result", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "presentLinkingResult", "presentMessagesEnabledState", "presentWatchVideo", "watchVideoId", "showFavorites", "presentCurrentPlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "presentFavoritesScreen", "phraseId", "phraseText", "translation", "topicId", "speakerName", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentIntonationResult", "audioSource", "imageSource", "presentUserIntonationPlayer", "presentEmptyIntonationPlayers", "presentFreeSpeakingResult", "recognizedText", "correctedText", "improvedIndices", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "goalCompleted", "presentGuidedSpeakingResult", "targetText", "presentGrammarSuggestions", "presentEmptyFreeSpeakingResult", "presentEmptyGuidedSpeakingResult", "translationsEnabled", "updateGuidedSpeakingHintsAndButtons", "presentRecordingProgressStart", "duration", "", "presentRecordingProgressStop", "presentTextLengthLimitWarning", "presentFreeSpeakingHint", "hintText", "presentFreeSpeakingHintSkeleton", "presentFreeSpeakingTranslationReady", "itemIndex", "presentShowAudioOnlyButton", "showAudioOnly", "presentItemsShowAudioOnlyState", "presentFreeSpeakingTooltips", "presentTryAgainTooltip", "presentTtsCompleted", "presentRemoteTextToSpeech", "ttsFile", "Ljava/io/File;", "presentLocalTextToSpeech", "text", "presentTextToSpeechStop", "presentWordsCollectionSelector", "presentLanguagesScreen", "presentRecognitionModel", "type", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPracticePresenter implements ChatPracticePresenterInput {
    private final WeakReference<ChatPracticeActivityInput> activity;

    public ChatPracticePresenter(WeakReference<ChatPracticeActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void close() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTextToSpeechInitialization() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTextToSpeechInitialization();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentLoaderState(boolean visible) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingHeader(int totalTasks, int completedTasks) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingHeader(totalTasks, completedTasks);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingVoice(String voiceName) {
        Intrinsics.checkNotNullParameter(voiceName, "voiceName");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingVoice(voiceName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTasksUpdate(int totalTasks, int completedTasks, List<FreeSpeakingTask> newCompletedTasks) {
        Intrinsics.checkNotNullParameter(newCompletedTasks, "newCompletedTasks");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTasksUpdate(totalTasks, completedTasks, newCompletedTasks);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentNormalHeader(String partnerName, String title, int totalPhrasesCount) {
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(title, "title");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayNormalHeader(partnerName, title, totalPhrasesCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentProgressUpdate(int value) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayProgressUpdate(value);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentMessages(List<ChatMessageItem> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayMessages(messages);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentNativeAudioAnimationPlay(boolean slowMode) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayNativeAudioAnimationPlay(slowMode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentNativeAudioAnimationStop() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayNativeAudioAnimationStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void bindUserInputControlsView(NextPhraseItem nextPhrase, FreeSpeakingTask currentTask) {
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.bindUserInputControlsView(nextPhrase, currentTask);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentUserInputControlsView() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayUserInputControlsView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentBottomPanelsHidden(boolean withAnimation) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayBottomPanelsHidden(withAnimation);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentUserIsSpeaking(boolean isSpeaking) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayUserIsSpeaking(isSpeaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentUserSpeechAmplitude(int amplitude) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayUserSpeechAmplitude(amplitude);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRecordingFinished() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRecordingFinished();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRecognitionError() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRecognitionError();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRecognitionPhrase(String textSource, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(indices, "indices");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRecognitionPhrase(textSource, indices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentCleanText() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayCleanText();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentCleanTranscription(List<String> targetSymbols) {
        Intrinsics.checkNotNullParameter(targetSymbols, "targetSymbols");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayCleanTranscription(targetSymbols);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void showUserAnswerInProgressOverlay() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.showUserAnswerInProgressOverlay();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void hideUserAnswerInProgressOverlay() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.hideUserAnswerInProgressOverlay();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentPartnerIsTyping(boolean withName) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayPartnerIsTyping(withName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFinishView() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFinishView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentUserAudioPreview(String filepath, boolean showAudioButton) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayUserAudioPreview(filepath, showAudioButton);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentReplayUserAudioButtonState(boolean isPlaying) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayReplayUserAudioButtonState(isPlaying);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentStartOverView() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayStartOverView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentContinueChat() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayContinueChat();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTryAgainView() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTryAgainView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentReadingChatRewardScreen(int quality, int chatId, Integer challengeId, boolean showGuidedSpeakingButton) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayReadingChatRewardScreen(quality, chatId, challengeId, showGuidedSpeakingButton);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingRewardScreen(int score, int totalTasks, int completedTasks, int wordsSpoken, int nativeness, String level, boolean available) {
        Intrinsics.checkNotNullParameter(level, "level");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingRewardScreen(score, totalTasks, completedTasks, wordsSpoken, nativeness, level, available);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentGuidedSpeakingRewardScreen(int score, int phrasesCount, int correctMeaning, int correctGrammar) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayGuidedSpeakingRewardScreen(score, phrasesCount, correctMeaning, correctGrammar);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentCongratulation() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayCongratulation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentPhraseButtonsState(boolean enabled) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayPhraseButtonsState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentStopPlayingAllRecordings() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayStopPlayingAllRecordings();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentStopPlayingAllRecordingsExcluding(int excludingIndex) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayStopPlayingAllRecordingsExcluding(excludingIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentStopIntonationAudio() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayStopIntonationAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentIssueReportModal(int chatId, String chatDifficulty, boolean isFreeSpeaking) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayIssueReportModal(chatId, chatDifficulty, isFreeSpeaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTranscriptionResult(ProcessedPronunciationResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTranscriptionResult(result);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentLinkingResult(boolean result) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayLinkingResult(result);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentMessagesEnabledState(boolean enabled) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayMessagesEnabledState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentWatchVideo(int watchVideoId, boolean showFavorites) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayWatchVideo(watchVideoId, showFavorites);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentCurrentPlaybackSpeed(ChatMessagePlaybackSpeed speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayCurrentPlaybackSpeed(speed);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFavoritesScreen(int phraseId, String phraseText, String translation, String chatDifficulty, int topicId, String speakerName, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(speakerName, "speakerName");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFavoritesScreen(phraseId, phraseText, translation, chatDifficulty, topicId, speakerName, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentIntonationResult(String audioSource, String imageSource) {
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayIntonationResult(audioSource, imageSource);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentUserIntonationPlayer(boolean visible) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayUserIntonationPlayer(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentEmptyIntonationPlayers() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayEmptyIntonationPlayers();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingResult(String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices, GrammarResult.Nativeness nativeness, boolean goalCompleted) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingResult(recognizedText, correctedText, improvedIndices, mistakeIndices, nativeness, goalCompleted);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentGuidedSpeakingResult(String targetText, boolean correctMeaning, String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices) {
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayGuidedSpeakingResult(targetText, correctMeaning, recognizedText, correctedText, improvedIndices, mistakeIndices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentGrammarSuggestions(String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayGrammarSuggestions(recognizedText, correctedText, mistakeIndices, improvedIndices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentEmptyFreeSpeakingResult() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayEmptyFreeSpeakingResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentEmptyGuidedSpeakingResult(boolean translationsEnabled) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayEmptyGuidedSpeakingResult(translationsEnabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void updateGuidedSpeakingHintsAndButtons(boolean translationsEnabled) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.updateGuidedSpeakingHintsAndButtons(translationsEnabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRecordingProgressStart(long duration) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRecordingProgressStart(duration);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRecordingProgressStop() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRecordingProgressStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTextLengthLimitWarning() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTextLengthLimitWarning();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingHint(boolean visible, String hintText) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingHint(visible, hintText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingHintSkeleton(boolean visible) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingHintSkeleton(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingTranslationReady(int itemIndex) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingTranslationReady(itemIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentShowAudioOnlyButton(boolean showAudioOnly) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayShowAudioOnlyButton(showAudioOnly);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentItemsShowAudioOnlyState() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayItemsShowAudioOnlyState();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentFreeSpeakingTooltips() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayFreeSpeakingTooltips();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTryAgainTooltip(boolean visible) {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTryAgainTooltip(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTtsCompleted() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTtsCompleted();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRemoteTextToSpeech(File ttsFile) {
        Intrinsics.checkNotNullParameter(ttsFile, "ttsFile");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRemoteTextToSpeech(ttsFile);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentLocalTextToSpeech(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayLocalTextToSpeech(text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentTextToSpeechStop() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayTextToSpeechStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentWordsCollectionSelector() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentLanguagesScreen() {
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayLanguagesScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput
    public void presentRecognitionModel(boolean visible, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ChatPracticeActivityInput chatPracticeActivityInput = this.activity.get();
        if (chatPracticeActivityInput != null) {
            chatPracticeActivityInput.displayRecognitionModel(visible, type);
        }
    }
}
