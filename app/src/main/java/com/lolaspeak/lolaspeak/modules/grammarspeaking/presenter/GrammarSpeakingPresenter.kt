package com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter;

import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingPresenter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0016\u0010\u0014\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J \u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0011H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u000bH\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0011H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020%H\u0016J\u0018\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020\u000bH\u0016J\b\u00104\u001a\u00020\bH\u0016J\u0018\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u000bH\u0016J\b\u00108\u001a\u00020\bH\u0016J\b\u00109\u001a\u00020\bH\u0016J(\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020%H\u0016J\u0010\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u0011H\u0016J\u0010\u0010A\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u000bH\u0016J\u0010\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/presenter/GrammarSpeakingPresenter;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/presenter/GrammarSpeakingPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/activity/GrammarSpeakingActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentLanguagesScreen", "presentReplayUserAudioButtonState", "isPlaying", "presentProgressBarTotal", "totalPhrasesCount", "", "presentProgressBarProgress", "progress", "presentTaskItems", "taskItems", "", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "presentCurrentTask", "currentTask", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "presentHintButtonState", "presentTryAgainView", "presentStartOverView", "presentUserInputControlsView", "presentUserInputControlsViewHidden", "presentContinueViewHidden", "presentEmptyResult", "presentWordsCollectionSelector", "presentFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentRecordingFinished", "presentRecognitionError", "presentUserIsSpeaking", "isSpeaking", "presentUserSpeechAmplitude", "amplitude", "presentUserAudioPreview", "filepath", "presentTaskResult", "recognizedText", "isCorrect", "presentFinishView", "presentRewardScreen", "quality", "nextPracticeAvailable", "presentChatComponentWaiting", "presentChatComponentReset", "presentGrammar", "sentence", "targetSentence", "grammarTask", "assignmentText", "presentIssueReportModal", "grammarSpeakingId", "presentTheoryButtonState", "presentTheory", "theoryId", "isAiContent", "presentActivityResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "presentCongratulation", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingPresenter implements GrammarSpeakingPresenterInput {
    private final WeakReference<GrammarSpeakingActivityInput> activity;

    public GrammarSpeakingPresenter(WeakReference<GrammarSpeakingActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void close() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentLoaderState(boolean visible) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentLanguagesScreen() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayLanguagesScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentReplayUserAudioButtonState(boolean isPlaying) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayReplayUserAudioButtonState(isPlaying);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentProgressBarTotal(int totalPhrasesCount) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayProgressBarTotal(totalPhrasesCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentProgressBarProgress(int progress) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayProgressBarProgress(progress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentTaskItems(List<GrammarSpeakingTaskItem> taskItems) {
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayTaskItems(taskItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentCurrentTask(GrammarSpeakingPhrase currentTask) {
        Intrinsics.checkNotNullParameter(currentTask, "currentTask");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayHintText(currentTask);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentHintButtonState(boolean visible) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayHintButtonState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentTryAgainView() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayTryAgainView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentStartOverView() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayStartOverView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentUserInputControlsView() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayUserInputControlsView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentUserInputControlsViewHidden() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayUserInputControlsViewHidden();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentContinueViewHidden() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayContinueViewHidden();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentEmptyResult() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayEmptyResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentWordsCollectionSelector() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentRecordingFinished() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayRecordingFinished();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentRecognitionError() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayRecognitionError();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentUserIsSpeaking(boolean isSpeaking) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayUserIsSpeaking(isSpeaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentUserSpeechAmplitude(int amplitude) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayUserSpeechAmplitude(amplitude);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentUserAudioPreview(String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayUserAudioPreview(filepath);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentTaskResult(String recognizedText, boolean isCorrect) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayTaskResult(recognizedText, isCorrect);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentFinishView() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayFinishView();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentRewardScreen(int quality, boolean nextPracticeAvailable) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayRewardScreen(quality, nextPracticeAvailable);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentChatComponentWaiting() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayChatComponentWaiting();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentChatComponentReset() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayChatComponentReset();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentGrammar(String sentence, String targetSentence, String grammarTask, String assignmentText) {
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
        Intrinsics.checkNotNullParameter(grammarTask, "grammarTask");
        Intrinsics.checkNotNullParameter(assignmentText, "assignmentText");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayGrammar(sentence, targetSentence, grammarTask, assignmentText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentIssueReportModal(int grammarSpeakingId) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayIssueReportModal(grammarSpeakingId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentTheoryButtonState(boolean visible) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayTheoryButtonState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentTheory(int theoryId, boolean isAiContent) {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayTheory(theoryId, isAiContent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentActivityResult(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayActivityResult(nextPractice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
    public void presentCongratulation() {
        GrammarSpeakingActivityInput grammarSpeakingActivityInput = this.activity.get();
        if (grammarSpeakingActivityInput != null) {
            grammarSpeakingActivityInput.displayCongratulation();
        }
    }
}
