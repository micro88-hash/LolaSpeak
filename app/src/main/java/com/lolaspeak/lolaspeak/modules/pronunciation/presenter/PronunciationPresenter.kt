package com.lolaspeak.lolaspeak.modules.pronunciation.presenter;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationPresenter.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0014H\u0016J\u0018\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0018H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0014H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0014H\u0016J\b\u0010/\u001a\u00020\bH\u0016J\u0010\u00100\u001a\u00020\b2\u0006\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0018H\u0016J\u0010\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0018H\u0016J\u0010\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0014H\u0016J\u0010\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u0014H\u0016J\u0018\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0014H\u0016JN\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u0002022\u0006\u00106\u001a\u00020\u00182\u0006\u0010?\u001a\u0002022\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u00112\u0006\u0010B\u001a\u00020\u00182\u0016\u0010C\u001a\u0012\u0012\u0004\u0012\u00020E0Dj\b\u0012\u0004\u0012\u00020E`FH\u0016J\b\u0010G\u001a\u00020\bH\u0016J\u001e\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u0002022\f\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u0011H\u0016JH\u0010L\u001a\u00020\b2\u0006\u00106\u001a\u00020\u00182\u0006\u0010>\u001a\u0002022\u0006\u0010M\u001a\u0002022\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u00182\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u0018H\u0016J\b\u0010U\u001a\u00020\bH\u0016J\b\u0010V\u001a\u00020\bH\u0016J\u0010\u0010W\u001a\u00020\b2\u0006\u0010X\u001a\u000202H\u0016J\u0010\u0010Y\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\u0018H\u0016J\b\u0010[\u001a\u00020\bH\u0016J\b\u0010\\\u001a\u00020\bH\u0016J\u0010\u0010]\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010^\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/presenter/PronunciationPresenter;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/presenter/PronunciationPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentState", "state", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationState;", "presentRecognitionResult", "recognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "presentPhrases", "phrases", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "translationsEnabled", "", "stopNativeSpeakerPlayer", "presentScoreResult", "score", "", "previousScore", "presentUserIsSpeaking", "value", "presentUserSpeechAmplitude", "presentReplayButtonPlay", "presentReplayButtonStop", "hideReplayButton", "showLoader", "hideLoader", "setPronunciationCardSoundsEnabled", "enabled", "setActivityResult", "pronunciationScore", "completedCount", "presentScrollProgress", "progress", "presentNextPhrase", "presentPrevPhrase", "presentNextButtonText", "isLast", "presentBottomButtons", "isFirst", "releaseResources", "presentTextToSpeech", "word", "", "presentCongratulation", "progressDelta", "presentIssueReportModal", "phraseId", "presentDifficulty", "isBeginnerModel", "presentTooDifficultWizard", "visible", "presentDetailsButton", "active", "presentPronunciationDetails", "phraseText", "phraseTranscription", "pronunciationResults", "", "sensitivity", "transcriptionElements", "Ljava/util/ArrayList;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "Lkotlin/collections/ArrayList;", "stopCongratulation", "presentRecognitionPhrase", "phrase", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentFavoritesAdd", "translation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "packId", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentWordsCollectionSelector", "stopVideo", "playVideo", "coverVideo", "playLocalVideo", "index", "presentTapAndSpeakTooltip", "presentFirstResultTooltips", "presentSecondPhraseTooltips", "presentReplayButtonTooltip", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationPresenter implements PronunciationPresenterInput {
    private final WeakReference<PronunciationActivityInput> activity;

    /* compiled from: PronunciationPresenter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PronunciationState.values().length];
            try {
                iArr[PronunciationState.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PronunciationState.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PronunciationState.RECORDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PronunciationState.RECOGNITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PronunciationPresenter(WeakReference<PronunciationActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void close() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentState(PronunciationState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            PronunciationActivityInput pronunciationActivityInput = this.activity.get();
            if (pronunciationActivityInput != null) {
                pronunciationActivityInput.displayInitialState();
                return;
            }
            return;
        }
        if (i == 2) {
            PronunciationActivityInput pronunciationActivityInput2 = this.activity.get();
            if (pronunciationActivityInput2 != null) {
                pronunciationActivityInput2.displayStoppedState();
                return;
            }
            return;
        }
        if (i == 3) {
            PronunciationActivityInput pronunciationActivityInput3 = this.activity.get();
            if (pronunciationActivityInput3 != null) {
                pronunciationActivityInput3.displayRecordingState();
                return;
            }
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        PronunciationActivityInput pronunciationActivityInput4 = this.activity.get();
        if (pronunciationActivityInput4 != null) {
            pronunciationActivityInput4.displayRecognitionState();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentRecognitionResult(ProcessedPronunciationResult recognitionResult) {
        Intrinsics.checkNotNullParameter(recognitionResult, "recognitionResult");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayRecognitionResult(recognitionResult);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentPhrases(List<PronunciationPhraseItem> phrases, boolean translationsEnabled) {
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayPhases(phrases, translationsEnabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void stopNativeSpeakerPlayer() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.stopNativeSpeakerPlayer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentScoreResult(int score, int previousScore) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayScoreResult(score, previousScore);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentUserIsSpeaking(boolean value) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayUserIsSpeaking(value);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentUserSpeechAmplitude(int value) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayUserSpeechAmplitude(value);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentReplayButtonPlay() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayReplayButtonPlay();
        }
        PronunciationActivityInput pronunciationActivityInput2 = this.activity.get();
        if (pronunciationActivityInput2 != null) {
            pronunciationActivityInput2.hideReplayButtonStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentReplayButtonStop() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayReplayButtonStop();
        }
        PronunciationActivityInput pronunciationActivityInput2 = this.activity.get();
        if (pronunciationActivityInput2 != null) {
            pronunciationActivityInput2.hideReplayButtonPlay();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void hideReplayButton() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.hideReplayButtonPlay();
        }
        PronunciationActivityInput pronunciationActivityInput2 = this.activity.get();
        if (pronunciationActivityInput2 != null) {
            pronunciationActivityInput2.hideReplayButtonStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void showLoader() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.showLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void hideLoader() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.hideLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void setPronunciationCardSoundsEnabled(boolean enabled) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.setPronunciationCardSoundsEnabled(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void setActivityResult(int pronunciationScore, int completedCount) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.setActivityResult(pronunciationScore, completedCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentScrollProgress(int progress) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayScrollProgress(progress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentNextPhrase() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayNextPhrase();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentPrevPhrase() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayPrevPhrase();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentNextButtonText(boolean isLast) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayNextButtonText(isLast);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentBottomButtons(boolean isFirst) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayBottomButtons(isFirst);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void releaseResources() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.releaseResources();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentTextToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.textToSpeech(word);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentCongratulation(int progressDelta) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayCongratulation(progressDelta);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentIssueReportModal(int phraseId) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayIssueReportModal(phraseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentDifficulty(boolean isBeginnerModel) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayDifficulty(isBeginnerModel);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentTooDifficultWizard(boolean visible) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayTooDifficultWizard(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentDetailsButton(boolean visible, boolean active) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayDetailsButton(visible, active);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentPronunciationDetails(String phraseText, int phraseId, String phraseTranscription, List<Float> pronunciationResults, int sensitivity, ArrayList<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranscription, "phraseTranscription");
        Intrinsics.checkNotNullParameter(pronunciationResults, "pronunciationResults");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayPronunciationDetails(phraseText, phraseId, phraseTranscription, pronunciationResults, sensitivity, transcriptionElements);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void stopCongratulation() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.stopCongratulation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentRecognitionPhrase(String phrase, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(indices, "indices");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayRecognitionPhrase(phrase, indices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentFavoritesAdd(int phraseId, String phraseText, String translation, FavoritesWordsAddedSource wordsAddedSource, int packId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayFavoritesAdd(phraseId, phraseText, translation, wordsAddedSource, packId, episodeId, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentWordsCollectionSelector() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void stopVideo() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.stopVideo();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void playVideo(String coverVideo) {
        Intrinsics.checkNotNullParameter(coverVideo, "coverVideo");
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.playVideo(coverVideo);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void playLocalVideo(int index) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.playLocalVideo(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentTapAndSpeakTooltip() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayTapAndSpeakTooltip();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentFirstResultTooltips() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayFirstResultTooltips();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentSecondPhraseTooltips(boolean translationsEnabled) {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displaySecondPhraseTooltips(translationsEnabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
    public void presentReplayButtonTooltip() {
        PronunciationActivityInput pronunciationActivityInput = this.activity.get();
        if (pronunciationActivityInput != null) {
            pronunciationActivityInput.displayReplayButtonTooltip();
        }
    }
}
