package com.lolaspeak.lolaspeak.modules.wordslist.presenter;

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListPresenter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016JN\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0016\u0010\u001a\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\u0016\u0010\u001e\u001a\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0014H\u0016J6\u0010!\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020\bH\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010.\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010/\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/presenter/WordsListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/presenter/WordsListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/activity/WordsListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentWordItems", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packTitle", "", "packIcon", "packEmoji", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "practiceAvailable", "expiresInMillis", "", "hasWordsAvailableForPractice", "presentItemUpdate", "presentPlay", "text", "presentStop", "presentSortModal", "sortOptions", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "presentWordsPractice", "selectedWords", "", "packId", "difficulty", "wordsCount", "presentFiveStarRateModal", "presentFirstWordsFeedbackModal", "presentDailyWordsWidgetModal", "presentWordsListReviewButtonTooltip", "presentWordInReviewHint", "presentWordsUserPackMenuModal", "presentDeleteCollectionAlert", "presentRenameCollection", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListPresenter implements WordsListPresenterInput {
    private final WeakReference<WordsListActivityInput> activity;

    public WordsListPresenter(WeakReference<WordsListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void close() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentLoaderState(boolean visible) {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentWordItems(WordsCollectionKind wordsCollectionKind, String packTitle, String packIcon, String packEmoji, List<WordListItem> items, boolean practiceAvailable, long expiresInMillis, boolean hasWordsAvailableForPractice) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packIcon, "packIcon");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(items, "items");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayWordItems(wordsCollectionKind, packTitle, packIcon, packEmoji, items, practiceAvailable, expiresInMillis, hasWordsAvailableForPractice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentItemUpdate(List<WordListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayItemUpdate(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentPlay(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayPlay(text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentStop() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentSortModal(List<SortKindItem> sortOptions) {
        Intrinsics.checkNotNullParameter(sortOptions, "sortOptions");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displaySortModal(sortOptions);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, int packId, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayWordsPractice(wordsCollectionKind, selectedWords, packId, difficulty, wordsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentFiveStarRateModal() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayFiveStarRateModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentFirstWordsFeedbackModal(int packId) {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayFirstWordsFeedbackModal(packId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentDailyWordsWidgetModal() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayDailyWordsWidgetModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentWordsListReviewButtonTooltip() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayWordsListReviewButtonTooltip();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentWordInReviewHint() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayWordInReviewHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentWordsUserPackMenuModal() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayWordsUserPackMenuModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentDeleteCollectionAlert(String packTitle) {
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayDeleteCollectionAlert(packTitle);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentRenameCollection(int packId, String packTitle, String packEmoji) {
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayRenameCollection(packId, packTitle, packEmoji);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentPaywall() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
    public void presentWinbackOffer() {
        WordsListActivityInput wordsListActivityInput = this.activity.get();
        if (wordsListActivityInput != null) {
            wordsListActivityInput.displayWinbackOffer();
        }
    }
}
