package com.lolaspeak.lolaspeak.modules.studybuddy.presenter;

import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyPresenter.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\u0018\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000bH\u0016J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\bH\u0016J \u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0019H\u0016JL\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\"2\f\u00101\u001a\b\u0012\u0004\u0012\u000203022\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00105\u001a\u00020\u000bH\u0016J!\u00106\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u00010\u00192\b\u00108\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\"H\u0016J\b\u0010<\u001a\u00020\bH\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010/\u001a\u00020\"H\u0016J\u0018\u0010>\u001a\u00020\b2\u0006\u0010/\u001a\u00020\"2\u0006\u0010?\u001a\u00020\u000bH\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010A\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0016H\u0016J\b\u0010B\u001a\u00020\bH\u0016J\u0016\u0010C\u001a\u00020\b2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E02H\u0016J\b\u0010F\u001a\u00020\bH\u0016J\u0010\u0010G\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0016H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/presenter/StudyBuddyPresenter;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/presenter/StudyBuddyPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentPermissionRequest", "presentPermissionCheckSuccess", "presentMediaVolumeMutedAlert", "presentMessageStep", "step", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyMessageStep;", "presentWordStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "isRepeatAfterMistake", "presentPhraseStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "presentInitialUIState", "stepsCount", "", "presentUserSpeechAmplitude", "amplitude", "presentStartRecording", "presentUserIsSpeaking", "isSpeaking", "presentRecordingAnimation", "presentHint", "hintText", "", "favoritesAvailable", "presentHintAudio", "hintAudio", "presentWordsCollectionSelector", "presentFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentMistakeDetails", "originalText", "originalTextEnglish", "recognizedText", "correctedText", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "presentIssueReportModal", "wordId", "phraseId", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "presentWordAddedNotification", "word", "presentRecordingFinished", "presentAnswerIsCorrect", "presentAnswerIsIncorrect", "showMistakeButton", "presentCorrectedWordAnswer", "presentCorrectedPhraseAnswer", "presentTaskAudioStop", "presentRewardScreen", "resultItems", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "presentMessageStepPause", "presentWordStepPause", "presentPhraseStepPause", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyPresenter implements StudyBuddyPresenterInput {
    private final WeakReference<StudyBuddyActivityInput> activity;

    public StudyBuddyPresenter(WeakReference<StudyBuddyActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void close() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentLoaderState(boolean visible) {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentPermissionRequest() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayPermissionRequest();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentPermissionCheckSuccess() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayPermissionCheckSuccess();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentMediaVolumeMutedAlert() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayMediaVolumeMutedAlert();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentMessageStep(StudyBuddyMessageStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayMessageStep(step);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentWordStep(StudyBuddyWordStep step, boolean isRepeatAfterMistake) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayWordStep(step, isRepeatAfterMistake);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentPhraseStep(StudyBuddyPhraseStep step, boolean isRepeatAfterMistake) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayPhraseStep(step, isRepeatAfterMistake);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentInitialUIState(int stepsCount) {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayInitialUIState(stepsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentUserSpeechAmplitude(int amplitude) {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayUserSpeechAmplitude(amplitude);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentStartRecording() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayStartRecording();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentUserIsSpeaking(boolean isSpeaking) {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayUserIsSpeaking(isSpeaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentRecordingAnimation() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayRecordingAnimation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentHint(String hintText, boolean favoritesAvailable) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayHint(hintText, favoritesAvailable);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentHintAudio(String hintAudio) {
        Intrinsics.checkNotNullParameter(hintAudio, "hintAudio");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayHintAudio(hintAudio);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentWordsCollectionSelector() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentMistakeDetails(String originalText, String originalTextEnglish, String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean incorrectMeaning) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(originalTextEnglish, "originalTextEnglish");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayMistakeDetails(originalText, originalTextEnglish, recognizedText, correctedText, mistakeIndices, improvedIndices, incorrectMeaning);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentIssueReportModal(Integer wordId, Integer phraseId) {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayIssueReportModal(wordId, phraseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentWordAddedNotification(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayWordAddedNotification(word);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentRecordingFinished() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayRecordingFinished();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentAnswerIsCorrect(String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayAnswerIsCorrect(recognizedText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentAnswerIsIncorrect(String recognizedText, boolean showMistakeButton) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayAnswerIsIncorrect(recognizedText, showMistakeButton);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentCorrectedWordAnswer(StudyBuddyWordStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayCorrectedWordAnswer(step);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentCorrectedPhraseAnswer(StudyBuddyPhraseStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayCorrectedPhraseAnswer(step);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentTaskAudioStop() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayTaskAudioStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentRewardScreen(List<StudyBuddyResultItem> resultItems) {
        Intrinsics.checkNotNullParameter(resultItems, "resultItems");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayRewardScreen(resultItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentMessageStepPause() {
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayMessageStepPause();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentWordStepPause(StudyBuddyWordStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayWordStepPause(step);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
    public void presentPhraseStepPause(StudyBuddyPhraseStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        StudyBuddyActivityInput studyBuddyActivityInput = this.activity.get();
        if (studyBuddyActivityInput != null) {
            studyBuddyActivityInput.displayPhraseStepPause(step);
        }
    }
}
