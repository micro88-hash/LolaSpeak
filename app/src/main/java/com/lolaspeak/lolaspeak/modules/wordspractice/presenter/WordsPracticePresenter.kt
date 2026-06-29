package com.lolaspeak.lolaspeak.modules.wordspractice.presenter;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticePresenter.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0016\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J \u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0016J\u0010\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001bH\u0016J\b\u0010'\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J6\u0010)\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u0015H\u0016J\u0018\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020 H\u0016J\u001e\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\rH\u0016J.\u00104\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u0002080\rH\u0016J\u0010\u00109\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010:\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u001bH\u0016J\u0010\u0010<\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010>\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010?\u001a\u00020 H\u0016J\u0018\u0010@\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u0015H\u0016J\u0018\u0010B\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\u001bH\u0016J\b\u0010D\u001a\u00020\bH\u0016J\b\u0010E\u001a\u00020\bH\u0016J\u0010\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020HH\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\u0015H\u0016J\b\u0010L\u001a\u00020\bH\u0016J\b\u0010M\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/presenter/WordsPracticePresenter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/presenter/WordsPracticePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/activity/WordsPracticeActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentCounter", "", "presentPermissionRequest", "close", "presentWordsPracticeItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "presentEmptyPracticeItems", "stopAudio", "showLoader", "hideLoader", "presentPracticeItem", "index", "", "presentPracticeItemCheck", "releaseResources", "presentWordsIssueReportModal", "contentId", "extendedType", "", "extendedContent", "presentGrammarIssueReportModal", "presentNextButtonState", "visible", "", "presentBottomGradient", "correct", "presentTextToSpeech", "word", "presentVoiceOver", "audio", "presentWordAudioDone", "presentSpacedRepetitionModal", "presentRewardScreen", "words", "correctAmount", "exercisesAmount", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "presentGrammarRewardScreen", "quality", "nextPracticeAvailable", "presentActivityPackIdAndWordsResult", "packId", "presentRecognitionResult", "textSource", "hypothesis", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentRecognitionProcessing", "presentRecordingFinished", "filepath", "presentFinalRecognitionResult", "presentRecognitionError", "presentUserIsSpeaking", "speaking", "presentUserSpeechAmplitude", "amplitude", "presentExtraRecognitionText", "recognizedText", "presentCantSpeakHint", "presentLanguagesScreen", "presentActivityNextPracticeResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "presentTheoryButtonState", "presentTheory", "theoryId", "playCongratulationAudio", "stopCongratulationAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticePresenter implements WordsPracticePresenterInput {
    private final WeakReference<WordsPracticeActivityInput> activity;

    public WordsPracticePresenter(WeakReference<WordsPracticeActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentCounter() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayCounter();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentPermissionRequest() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayPermissionRequest();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void close() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentWordsPracticeItems(List<WordsPracticeItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayWordsPracticeItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentEmptyPracticeItems() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayEmptyPracticeItems();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void stopAudio() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.stopAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void showLoader() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.showLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void hideLoader() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.hideLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentPracticeItem(int index) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayPracticeItem(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentPracticeItemCheck(int index) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayPracticeItemCheck(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void releaseResources() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.releaseResources();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentWordsIssueReportModal(int contentId, String extendedType, String extendedContent) {
        Intrinsics.checkNotNullParameter(extendedType, "extendedType");
        Intrinsics.checkNotNullParameter(extendedContent, "extendedContent");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayWordsIssueReportModal(contentId, extendedType, extendedContent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentGrammarIssueReportModal(int contentId) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayGrammarIssueReportModal(contentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentNextButtonState(boolean visible) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayNextButtonState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentBottomGradient(boolean visible, boolean correct) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayBottomGradient(visible, correct);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentTextToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayTextToSpeech(word);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentVoiceOver(String audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayVoiceOver(audio);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentWordAudioDone() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayWordAudioDone();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentSpacedRepetitionModal(boolean visible) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displaySpacedRepetitionModal(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentRewardScreen(List<Integer> words, int correctAmount, int exercisesAmount, int wordsLearnedBeforePractice, int wordsInProgressBeforePractice) {
        Intrinsics.checkNotNullParameter(words, "words");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayRewardScreen(words, correctAmount, exercisesAmount, wordsLearnedBeforePractice, wordsInProgressBeforePractice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentGrammarRewardScreen(int quality, boolean nextPracticeAvailable) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayGrammarRewardScreen(quality, nextPracticeAvailable);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentActivityPackIdAndWordsResult(int packId, List<Integer> words) {
        Intrinsics.checkNotNullParameter(words, "words");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayActivityPackIdAndWordsResult(packId, words);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentRecognitionResult(int index, String textSource, String hypothesis, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        Intrinsics.checkNotNullParameter(indices, "indices");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayRecognitionResult(index, textSource, hypothesis, indices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentRecognitionProcessing(int index) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayRecognitionProcessing(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentRecordingFinished(int index, String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayRecordingFinished(index, filepath);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentFinalRecognitionResult(int index) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayFinalRecognitionResult(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentRecognitionError(int index) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayRecognitionError(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentUserIsSpeaking(int index, boolean speaking) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayUserIsSpeaking(index, speaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentUserSpeechAmplitude(int index, int amplitude) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayUserSpeechAmplitude(index, amplitude);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentExtraRecognitionText(int index, String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayExtraRecognitionText(index, recognizedText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentCantSpeakHint() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayCantSpeakHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentLanguagesScreen() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayLanguagesScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentActivityNextPracticeResult(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayActivityNextPracticeResult(nextPractice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentTheoryButtonState(boolean visible) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayTheoryButtonState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void presentTheory(int theoryId) {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.displayTheory(theoryId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void playCongratulationAudio() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.playCongratulationAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput
    public void stopCongratulationAudio() {
        WordsPracticeActivityInput wordsPracticeActivityInput = this.activity.get();
        if (wordsPracticeActivityInput != null) {
            wordsPracticeActivityInput.stopCongratulationAudio();
        }
    }
}
