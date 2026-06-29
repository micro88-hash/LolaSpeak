package com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter;

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import java.util.List;
import kotlin.Metadata;

/* compiled from: GrammarSpeakingPresenterInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\fH&J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J \u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\fH&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0006H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\fH&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020 H&J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0006H&J\b\u0010/\u001a\u00020\u0003H&J\u0018\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0006H&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&J(\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020 2\u0006\u00109\u001a\u00020 H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\fH&J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0006H&J\u0010\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020BH&J\b\u0010C\u001a\u00020\u0003H&¨\u0006DÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/presenter/GrammarSpeakingPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentLanguagesScreen", "presentReplayUserAudioButtonState", "isPlaying", "presentProgressBarTotal", "totalPhrasesCount", "", "presentProgressBarProgress", "progress", "presentTaskItems", "taskItems", "", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "presentCurrentTask", "currentTask", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "presentHintButtonState", "presentTryAgainView", "presentStartOverView", "presentUserInputControlsView", "presentUserInputControlsViewHidden", "presentContinueViewHidden", "presentEmptyResult", "presentWordsCollectionSelector", "presentFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentRecordingFinished", "presentRecognitionError", "presentUserIsSpeaking", "isSpeaking", "presentUserSpeechAmplitude", "amplitude", "presentUserAudioPreview", "filepath", "presentTaskResult", "recognizedText", "isCorrect", "presentFinishView", "presentRewardScreen", "quality", "nextPracticeAvailable", "presentChatComponentWaiting", "presentChatComponentReset", "presentGrammar", "sentence", "targetSentence", "grammarTask", "assignmentText", "presentIssueReportModal", "grammarSpeakingId", "presentTheoryButtonState", "presentTheory", "theoryId", "isAiContent", "presentActivityResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "presentCongratulation", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarSpeakingPresenterInput {
    void close();

    void presentActivityResult(GrammarNextPractice nextPractice);

    void presentChatComponentReset();

    void presentChatComponentWaiting();

    void presentCongratulation();

    void presentContinueViewHidden();

    void presentCurrentTask(GrammarSpeakingPhrase currentTask);

    void presentEmptyResult();

    void presentFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void presentFinishView();

    void presentGrammar(String sentence, String targetSentence, String grammarTask, String assignmentText);

    void presentHintButtonState(boolean visible);

    void presentIssueReportModal(int grammarSpeakingId);

    void presentLanguagesScreen();

    void presentLoaderState(boolean visible);

    void presentProgressBarProgress(int progress);

    void presentProgressBarTotal(int totalPhrasesCount);

    void presentRecognitionError();

    void presentRecordingFinished();

    void presentReplayUserAudioButtonState(boolean isPlaying);

    void presentRewardScreen(int quality, boolean nextPracticeAvailable);

    void presentStartOverView();

    void presentTaskItems(List<GrammarSpeakingTaskItem> taskItems);

    void presentTaskResult(String recognizedText, boolean isCorrect);

    void presentTheory(int theoryId, boolean isAiContent);

    void presentTheoryButtonState(boolean visible);

    void presentTryAgainView();

    void presentUserAudioPreview(String filepath);

    void presentUserInputControlsView();

    void presentUserInputControlsViewHidden();

    void presentUserIsSpeaking(boolean isSpeaking);

    void presentUserSpeechAmplitude(int amplitude);

    void presentWordsCollectionSelector();
}
