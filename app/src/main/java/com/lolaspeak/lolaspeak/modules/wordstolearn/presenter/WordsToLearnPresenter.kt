package com.lolaspeak.lolaspeak.modules.wordstolearn.presenter;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsToLearnPresenter.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\fH\u0016J\u0016\u0010\u0016\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\fH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u000eH\u0016J\u0010\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/presenter/WordsToLearnPresenter;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/presenter/WordsToLearnPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/activity/WordsToLearnActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentSelectedWordsResult", "words", "", "", "launchedFromWidget", "", "presentAlreadyLearnedWordsResult", "presentLoaderState", "visible", "presentSelectedWordsCount", "selectedCount", "presentTotalWordsCount", "totalCount", "presentWordsToLearn", "wordsToLearn", "", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "presentIssueReportModal", "wordId", "presentWordItem", "index", "presentWordSoundPlay", "audio", "", "presentWordSoundStop", "presentNoMoreWordsModal", "presentButtonsEnabledState", "enabled", "presentWordsToLearnTooltips", "translationsEnabled", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsToLearnPresenter implements WordsToLearnPresenterInput {
    private final WeakReference<WordsToLearnActivityInput> activity;

    public WordsToLearnPresenter(WeakReference<WordsToLearnActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void close() {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentSelectedWordsResult(Set<Integer> words, boolean launchedFromWidget) {
        Intrinsics.checkNotNullParameter(words, "words");
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displaySelectedWordsResult(words, launchedFromWidget);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentAlreadyLearnedWordsResult() {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayAlreadyLearnedWordsResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentLoaderState(boolean visible) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentSelectedWordsCount(int selectedCount) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displaySelectedWordsCount(selectedCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentTotalWordsCount(int totalCount) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayTotalWordsCount(totalCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentWordsToLearn(List<WordsToLearnItem> wordsToLearn) {
        Intrinsics.checkNotNullParameter(wordsToLearn, "wordsToLearn");
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayWordsToLearn(wordsToLearn);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentIssueReportModal(int wordId) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayIssueReportModal(wordId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentWordItem(int index) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayWordItem(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentWordSoundPlay(String audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayWordSoundPlay(audio);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentWordSoundStop() {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayWordSoundStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentNoMoreWordsModal() {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayNoMoreWordsModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentButtonsEnabledState(boolean enabled) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayButtonsEnabledState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
    public void presentWordsToLearnTooltips(boolean translationsEnabled) {
        WordsToLearnActivityInput wordsToLearnActivityInput = this.activity.get();
        if (wordsToLearnActivityInput != null) {
            wordsToLearnActivityInput.displayWordsToLearnTooltips(translationsEnabled);
        }
    }
}
